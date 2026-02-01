package com.acme.franchise.infrastructure.persistence.repository;

import com.acme.franchise.infrastructure.persistence.document.FranchiseDocument;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface FranchiseMongoRepository extends ReactiveCrudRepository<FranchiseDocument, String> {
  Mono<Boolean> existsByName(String name);
}
