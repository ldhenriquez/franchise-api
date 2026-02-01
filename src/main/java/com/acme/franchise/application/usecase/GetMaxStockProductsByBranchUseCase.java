package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Branch;
import com.acme.franchise.domain.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class GetMaxStockProductsByBranchUseCase {

  public record Result(
      String branchId,
      String branchName,
      String productId,
      String productName,
      int stock
  ) {}

  private final FranchiseRepositoryPort franchiseRepository;
  private final BranchRepositoryPort branchRepository;
  private final ProductRepositoryPort productRepository;

  public GetMaxStockProductsByBranchUseCase(
      FranchiseRepositoryPort franchiseRepository,
      BranchRepositoryPort branchRepository,
      ProductRepositoryPort productRepository
  ) {
    this.franchiseRepository = franchiseRepository;
    this.branchRepository = branchRepository;
    this.productRepository = productRepository;
  }

  public Flux<Result> execute(String franchiseId) {
    Mono<Void> ensureFranchiseExists = franchiseRepository.findById(franchiseId)
        .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found: " + franchiseId)))
        .then();

    return ensureFranchiseExists.thenMany(
        branchRepository.findByFranchiseId(franchiseId)
            .flatMap(branch -> topProductForBranch(branch)
                .map(product -> new Result(
                    branch.id(),
                    branch.name(),
                    product.id(),
                    product.name(),
                    product.stock()
                ))
            )
    );
  }

  private Mono<Product> topProductForBranch(Branch branch) {
    return productRepository.findTopByBranchIdOrderByStockDesc(branch.id())
        .switchIfEmpty(Mono.empty());
  }
}
