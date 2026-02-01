package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Branch;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AddBranchUseCase {

  private final FranchiseRepositoryPort franchiseRepository;
  private final BranchRepositoryPort branchRepository;

  public AddBranchUseCase(
      FranchiseRepositoryPort franchiseRepository,
      BranchRepositoryPort branchRepository
  ) {
    this.franchiseRepository = franchiseRepository;
    this.branchRepository = branchRepository;
  }

  public Mono<Branch> execute(String franchiseId, String branchName) {
    final String normalized = normalize(branchName);

    return franchiseRepository.findById(franchiseId)
        .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found: " + franchiseId)))
        .flatMap(franchise -> branchRepository.save(new Branch(null, franchise.id(), normalized)));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
