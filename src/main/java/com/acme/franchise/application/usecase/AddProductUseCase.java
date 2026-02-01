package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.exception.BadRequestException;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AddProductUseCase {

  private final BranchRepositoryPort branchRepository;
  private final ProductRepositoryPort productRepository;

  public AddProductUseCase(
      BranchRepositoryPort branchRepository,
      ProductRepositoryPort productRepository
  ) {
    this.branchRepository = branchRepository;
    this.productRepository = productRepository;
  }

  public Mono<Product> execute(String branchId, String productName, int stock) {
    if (stock < 0) {
      return Mono.error(new BadRequestException("Stock must be >= 0"));
    }
    final String normalized = normalize(productName);

    return branchRepository.findById(branchId)
        .switchIfEmpty(Mono.error(new NotFoundException("Branch not found: " + branchId)))
        .flatMap(branch -> productRepository.save(new Product(null, branch.id(), normalized, stock)));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
