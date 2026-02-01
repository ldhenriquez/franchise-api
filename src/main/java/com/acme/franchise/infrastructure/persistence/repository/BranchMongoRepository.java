package com.acme.franchise.infrastructure.persistence.repository;

import com.acme.franchise.infrastructure.persistence.document.BranchDocument;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BranchMongoRepository extends ReactiveCrudRepository<BranchDocument, String> {
  Flux<BranchDocument> findByFranchiseId(String franchiseId);
}
