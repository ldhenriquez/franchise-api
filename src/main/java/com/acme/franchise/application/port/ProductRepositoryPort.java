package com.acme.franchise.application.port;

import com.acme.franchise.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepositoryPort {
  Mono<Product> save(Product product);
  Mono<Product> findById(String id);
  Flux<Product> findByBranchId(String branchId);
  Mono<Void> deleteById(String id);
  Mono<Product> updateStock(String id, int newStock);
  Mono<Product> rename(String id, String newName);
  Mono<Product> findTopByBranchIdOrderByStockDesc(String branchId);
}
