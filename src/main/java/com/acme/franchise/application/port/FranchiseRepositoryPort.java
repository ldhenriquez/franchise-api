package com.acme.franchise.application.port;

import com.acme.franchise.domain.model.Franchise;
import reactor.core.publisher.Mono;

public interface FranchiseRepositoryPort {
  Mono<Franchise> save(Franchise franchise);
  Mono<Franchise> findById(String id);
  Mono<Boolean> existsByName(String name);
  Mono<Franchise> rename(String id, String newName);
}
