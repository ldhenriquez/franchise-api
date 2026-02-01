package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.domain.exception.ConflictException;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Franchise;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RenameFranchiseUseCase {

  private final FranchiseRepositoryPort franchiseRepository;

  public RenameFranchiseUseCase(FranchiseRepositoryPort franchiseRepository) {
    this.franchiseRepository = franchiseRepository;
  }

  public Mono<Franchise> execute(String franchiseId, String newName) {
    final String normalized = normalize(newName);

    return franchiseRepository.findById(franchiseId)
        .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found: " + franchiseId)))
        .then(franchiseRepository.existsByName(normalized))
        .flatMap(exists -> exists
            ? Mono.error(new ConflictException("A franchise with that name already exists"))
            : franchiseRepository.rename(franchiseId, normalized));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
