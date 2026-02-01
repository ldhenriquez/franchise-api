package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.domain.exception.ConflictException;
import com.acme.franchise.domain.model.Franchise;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class CreateFranchiseUseCaseTest {

  @Test
  void createsFranchiseWhenNameDoesNotExist() {
    FranchiseRepositoryPort repo = Mockito.mock(FranchiseRepositoryPort.class);
    Mockito.when(repo.existsByName("My Franchise")).thenReturn(Mono.just(false));
    Mockito.when(repo.save(Mockito.any()))
        .thenAnswer(inv -> Mono.just(new Franchise("f1", ((Franchise) inv.getArgument(0)).name())));

    CreateFranchiseUseCase useCase = new CreateFranchiseUseCase(repo);

    StepVerifier.create(useCase.execute(" My Franchise "))
        .expectNextMatches(f -> f.id().equals("f1") && f.name().equals("My Franchise"))
        .verifyComplete();
  }

  @Test
  void failsWhenNameAlreadyExists() {
    FranchiseRepositoryPort repo = Mockito.mock(FranchiseRepositoryPort.class);
    Mockito.when(repo.existsByName("My Franchise")).thenReturn(Mono.just(true));

    CreateFranchiseUseCase useCase = new CreateFranchiseUseCase(repo);

    StepVerifier.create(useCase.execute("My Franchise"))
        .expectError(ConflictException.class)
        .verify();
  }
}
