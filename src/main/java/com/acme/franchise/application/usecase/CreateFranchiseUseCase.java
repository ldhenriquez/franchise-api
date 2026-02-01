package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.domain.exception.ConflictException;
import com.acme.franchise.domain.model.Franchise;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CreateFranchiseUseCase {

  private final FranchiseRepositoryPort franchiseRepository;

  public CreateFranchiseUseCase(FranchiseRepositoryPort franchiseRepository) {
    this.franchiseRepository = franchiseRepository;
  }

  public Mono<Franchise> execute(String name) {
    final String normalized = normalize(name);

    return franchiseRepository.existsByName(normalized)
        .flatMap(exists -> exists
            ? Mono.error(new ConflictException("A franchise with that name already exists"))
            : franchiseRepository.save(new Franchise(null, normalized)));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
