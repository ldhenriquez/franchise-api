package com.acme.franchise.application.usecase;

import com.acme.franchise.application.port.BranchRepositoryPort;
import com.acme.franchise.application.port.FranchiseRepositoryPort;
import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.model.Branch;
import com.acme.franchise.domain.model.Franchise;
import com.acme.franchise.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

class GetMaxStockProductsByBranchUseCaseTest {

  @Test
  void returnsTopProductPerBranch() {
    FranchiseRepositoryPort franchiseRepo = Mockito.mock(FranchiseRepositoryPort.class);
    BranchRepositoryPort branchRepo = Mockito.mock(BranchRepositoryPort.class);
    ProductRepositoryPort productRepo = Mockito.mock(ProductRepositoryPort.class);

    Mockito.when(franchiseRepo.findById("f1")).thenReturn(Mono.just(new Franchise("f1", "F1")));

    Branch b1 = new Branch("b1", "f1", "Centro");
    Branch b2 = new Branch("b2", "f1", "Norte");

    Mockito.when(branchRepo.findByFranchiseId("f1")).thenReturn(Flux.just(b1, b2));
    Mockito.when(productRepo.findTopByBranchIdOrderByStockDesc("b1"))
        .thenReturn(Mono.just(new Product("p1", "b1", "A", 10)));
    Mockito.when(productRepo.findTopByBranchIdOrderByStockDesc("b2"))
        .thenReturn(Mono.just(new Product("p2", "b2", "B", 20)));

    GetMaxStockProductsByBranchUseCase useCase = new GetMaxStockProductsByBranchUseCase(franchiseRepo, branchRepo, productRepo);

    StepVerifier.create(useCase.execute("f1"))
        .expectNextMatches(r -> r.branchId().equals("b1") && r.productId().equals("p1") && r.stock() == 10)
        .expectNextMatches(r -> r.branchId().equals("b2") && r.productId().equals("p2") && r.stock() == 20)
        .verifyComplete();
  }

  @Test
  void skipsBranchesWithoutProducts() {
    FranchiseRepositoryPort franchiseRepo = Mockito.mock(FranchiseRepositoryPort.class);
    BranchRepositoryPort branchRepo = Mockito.mock(BranchRepositoryPort.class);
    ProductRepositoryPort productRepo = Mockito.mock(ProductRepositoryPort.class);

    Mockito.when(franchiseRepo.findById("f1")).thenReturn(Mono.just(new Franchise("f1", "F1")));

    Branch b1 = new Branch("b1", "f1", "Centro");
    Mockito.when(branchRepo.findByFranchiseId("f1")).thenReturn(Flux.just(b1));
    Mockito.when(productRepo.findTopByBranchIdOrderByStockDesc("b1")).thenReturn(Mono.empty());

    GetMaxStockProductsByBranchUseCase useCase = new GetMaxStockProductsByBranchUseCase(franchiseRepo, branchRepo, productRepo);

    StepVerifier.create(useCase.execute("f1"))
        .verifyComplete();
  }
}
