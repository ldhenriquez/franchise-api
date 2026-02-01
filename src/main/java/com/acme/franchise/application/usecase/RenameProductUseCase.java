package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RenameProductUseCase {

  private final ProductRepositoryPort productRepository;

  public RenameProductUseCase(ProductRepositoryPort productRepository) {
    this.productRepository = productRepository;
  }

  public Mono<Product> execute(String productId, String newName) {
    final String normalized = normalize(newName);

    return productRepository.findById(productId)
        .switchIfEmpty(Mono.error(new NotFoundException("Product not found: " + productId)))
        .then(productRepository.rename(productId, normalized));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
