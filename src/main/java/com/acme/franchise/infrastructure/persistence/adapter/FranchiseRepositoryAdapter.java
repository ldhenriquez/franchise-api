package com.acme.franchise.infrastructure.persistence.adapter;

import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.domain.model.Franchise;
import com.acme.franchise.infrastructure.persistence.document.FranchiseDocument;
import com.acme.franchise.infrastructure.persistence.repository.FranchiseMongoRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class FranchiseRepositoryAdapter implements FranchiseRepositoryPort {

  private final FranchiseMongoRepository repository;

  public FranchiseRepositoryAdapter(FranchiseMongoRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<Franchise> save(Franchise franchise) {
    FranchiseDocument doc = new FranchiseDocument(franchise.id(), franchise.name());
    return repository.save(doc).map(FranchiseRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Franchise> findById(String id) {
    return repository.findById(id).map(FranchiseRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Boolean> existsByName(String name) {
    return repository.existsByName(name);
  }

  @Override
  public Mono<Franchise> rename(String id, String newName) {
    return repository.findById(id)
        .flatMap(doc -> {
          doc.setName(newName);
          return repository.save(doc);
        })
        .map(FranchiseRepositoryAdapter::toDomain);
  }

  private static Franchise toDomain(FranchiseDocument doc) {
    return new Franchise(doc.getId(), doc.getName());
  }
}
