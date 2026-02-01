package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.exception.NotFoundException;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class DeleteProductFromBranchUseCase {

  private final ProductRepositoryPort productRepository;

  public DeleteProductFromBranchUseCase(ProductRepositoryPort productRepository) {
    this.productRepository = productRepository;
  }

  public Mono<Void> execute(String branchId, String productId) {
    return productRepository.findById(productId)
        .switchIfEmpty(Mono.error(new NotFoundException("Product not found: " + productId)))
        .flatMap(product -> {
          if (!product.branchId().equals(branchId)) {
            return Mono.error(new NotFoundException("Product " + productId + " does not belong to branch " + branchId));
          }
          return productRepository.deleteById(productId);
        });
  }
}
