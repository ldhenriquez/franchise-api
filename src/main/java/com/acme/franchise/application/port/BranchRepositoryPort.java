package com.acme.franchise.application.port;

import com.acme.franchise.domain.model.Branch;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BranchRepositoryPort {
  Mono<Branch> save(Branch branch);
  Mono<Branch> findById(String id);
  Flux<Branch> findByFranchiseId(String franchiseId);
  Mono<Branch> rename(String id, String newName);
}
