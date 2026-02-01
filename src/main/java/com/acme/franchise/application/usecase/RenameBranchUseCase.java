package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.domain.exception.NotFoundException;
import com.acme.franchise.domain.model.Branch;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class RenameBranchUseCase {

  private final BranchRepositoryPort branchRepository;

  public RenameBranchUseCase(BranchRepositoryPort branchRepository) {
    this.branchRepository = branchRepository;
  }

  public Mono<Branch> execute(String branchId, String newName) {
    final String normalized = normalize(newName);

    return branchRepository.findById(branchId)
        .switchIfEmpty(Mono.error(new NotFoundException("Branch not found: " + branchId)))
        .then(branchRepository.rename(branchId, normalized));
  }

  private static String normalize(String name) {
    return name == null ? null : name.trim();
  }
}
