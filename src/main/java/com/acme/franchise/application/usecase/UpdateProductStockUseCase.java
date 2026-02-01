package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.exception.BadRequestException;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UpdateProductStockUseCase {

  private final ProductRepositoryPort productRepository;

  public UpdateProductStockUseCase(ProductRepositoryPort productRepository) {
    this.productRepository = productRepository;
  }

  public Mono<Product> execute(String productId, int newStock) {
    if (newStock < 0) {
      return Mono.error(new BadRequestException("Stock must be >= 0"));
    }

    return productRepository.findById(productId)
        .switchIfEmpty(Mono.error(new NotFoundException("Product not found: " + productId)))
        .then(productRepository.updateStock(productId, newStock));
  }
}
