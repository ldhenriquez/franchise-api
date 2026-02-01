package com.acme.franchise.api.controller;

import com.acme.franchise.application.usecase.AddBranchUseCase;
import com.acme.franchise.application.usecase.CreateFranchiseUseCase;
import com.acme.franchise.application.usecase.GetMaxStockProductsByBranchUseCase;
import com.acme.franchise.application.usecase.RenameFranchiseUseCase;
import com.acme.franchise.domain.model.Branch;
import com.acme.franchise.domain.model.Franchise;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.beans.factory.annotation.Autowired;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@WebFluxTest(controllers = FranchiseController.class)
class FranchiseControllerTest {

  @Autowired
  WebTestClient webTestClient;

  @MockBean
  CreateFranchiseUseCase createFranchiseUseCase;

  @MockBean
  AddBranchUseCase addBranchUseCase;

  @MockBean
  GetMaxStockProductsByBranchUseCase maxStockUseCase;

  @MockBean
  RenameFranchiseUseCase renameFranchiseUseCase;

  @Test
  void createFranchiseReturns201() {
    Mockito.when(createFranchiseUseCase.execute("Franquicia X"))
        .thenReturn(Mono.just(new Franchise("f1", "Franquicia X")));

    webTestClient.post()
        .uri("/api/franchises")
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue("{\"name\":\"Franquicia X\"}")
        .exchange()
        .expectStatus().isCreated()
        .expectBody()
        .jsonPath("$.id").isEqualTo("f1")
        .jsonPath("$.name").isEqualTo("Franquicia X");
  }

  @Test
  void addBranchReturns201() {
    Mockito.when(addBranchUseCase.execute("f1", "Sucursal Centro"))
        .thenReturn(Mono.just(new Branch("b1", "f1", "Sucursal Centro")));

    webTestClient.post()
        .uri("/api/franchises/f1/branches")
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue("{\"name\":\"Sucursal Centro\"}")
        .exchange()
        .expectStatus().isCreated()
        .expectBody()
        .jsonPath("$.id").isEqualTo("b1")
        .jsonPath("$.franchiseId").isEqualTo("f1");
  }

  @Test
  void maxStockReturnsList() {
    Mockito.when(maxStockUseCase.execute("f1"))
        .thenReturn(Flux.just(
            new GetMaxStockProductsByBranchUseCase.Result("b1","Centro","p1","A",10)
        ));

    webTestClient.get()
        .uri("/api/franchises/f1/max-stock-products")
        .exchange()
        .expectStatus().isOk()
        .expectBody()
        .jsonPath("$[0].branchId").isEqualTo("b1")
        .jsonPath("$[0].productId").isEqualTo("p1");
  }
}
