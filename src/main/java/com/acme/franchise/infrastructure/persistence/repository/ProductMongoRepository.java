package com.acme.franchise.infrastructure.persistence.repository;

import com.acme.franchise.infrastructure.persistence.document.ProductDocument;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductMongoRepository extends ReactiveCrudRepository<ProductDocument, String> {
  Flux<ProductDocument> findByBranchId(String branchId);
  Mono<ProductDocument> findFirstByBranchIdOrderByStockDesc(String branchId);
}
