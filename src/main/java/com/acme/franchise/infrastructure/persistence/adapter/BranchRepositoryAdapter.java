package com.acme.franchise.infrastructure.persistence.adapter;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.domain.model.Branch;
import com.acme.franchise.infrastructure.persistence.document.BranchDocument;
import com.acme.franchise.infrastructure.persistence.repository.BranchMongoRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class BranchRepositoryAdapter implements BranchRepositoryPort {

  private final BranchMongoRepository repository;

  public BranchRepositoryAdapter(BranchMongoRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<Branch> save(Branch branch) {
    BranchDocument doc = new BranchDocument(branch.id(), branch.franchiseId(), branch.name());
    return repository.save(doc).map(BranchRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Branch> findById(String id) {
    return repository.findById(id).map(BranchRepositoryAdapter::toDomain);
  }

  @Override
  public Flux<Branch> findByFranchiseId(String franchiseId) {
    return repository.findByFranchiseId(franchiseId).map(BranchRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Branch> rename(String id, String newName) {
    return repository.findById(id)
        .flatMap(doc -> {
          doc.setName(newName);
          return repository.save(doc);
        })
        .map(BranchRepositoryAdapter::toDomain);
  }

  private static Branch toDomain(BranchDocument doc) {
    return new Branch(doc.getId(), doc.getFranchiseId(), doc.getName());
  }
}
