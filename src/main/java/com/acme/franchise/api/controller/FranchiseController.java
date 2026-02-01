package com.acme.franchise.api.controller;

import com.acme.franchise.api.dto.FranchiseRequests;
import com.acme.franchise.api.dto.Responses;
import com.acme.franchise.application.usecase.AddBranchUseCase;
import com.acme.franchise.application.usecase.CreateFranchiseUseCase;
import com.acme.franchise.application.usecase.GetMaxStockProductsByBranchUseCase;
import com.acme.franchise.application.usecase.RenameFranchiseUseCase;
import com.acme.franchise.domain.model.Branch;
import com.acme.franchise.domain.model.Franchise;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/franchises")
@Validated
public class FranchiseController {

  private final CreateFranchiseUseCase createFranchise;
  private final AddBranchUseCase addBranch;
  private final GetMaxStockProductsByBranchUseCase getMaxStockProducts;
  private final RenameFranchiseUseCase renameFranchise;

  public FranchiseController(
      CreateFranchiseUseCase createFranchise,
      AddBranchUseCase addBranch,
      GetMaxStockProductsByBranchUseCase getMaxStockProducts,
      RenameFranchiseUseCase renameFranchise
  ) {
    this.createFranchise = createFranchise;
    this.addBranch = addBranch;
    this.getMaxStockProducts = getMaxStockProducts;
    this.renameFranchise = renameFranchise;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Mono<Responses.FranchiseResponse> create(@Valid @RequestBody FranchiseRequests.CreateFranchiseRequest request) {
    return createFranchise.execute(request.name())
        .map(FranchiseController::toResponse);
  }

  @PostMapping("/{franchiseId}/branches")
  @ResponseStatus(HttpStatus.CREATED)
  public Mono<Responses.BranchResponse> addBranch(
      @PathVariable("franchiseId") String franchiseId,
      @Valid @RequestBody FranchiseRequests.AddBranchRequest request
  ) {
    return addBranch.execute(franchiseId, request.name())
        .map(FranchiseController::toResponse);
  }

  @GetMapping("/{franchiseId}/max-stock-products")
  public Flux<Responses.MaxStockProductResponse> maxStockProducts(@PathVariable("franchiseId") String franchiseId) {
    return getMaxStockProducts.execute(franchiseId)
        .map(r -> new Responses.MaxStockProductResponse(
            r.branchId(),
            r.branchName(),
            r.productId(),
            r.productName(),
            r.stock()
        ));
  }

  @PatchMapping("/{franchiseId}/name")
  public Mono<Responses.FranchiseResponse> rename(
      @PathVariable("franchiseId") String franchiseId,
      @Valid @RequestBody FranchiseRequests.RenameRequest request
  ) {
    return renameFranchise.execute(franchiseId, request.name())
        .map(FranchiseController::toResponse);
  }

  private static Responses.FranchiseResponse toResponse(Franchise f) {
    return new Responses.FranchiseResponse(f.id(), f.name());
  }

  private static Responses.BranchResponse toResponse(Branch b) {
    return new Responses.BranchResponse(b.id(), b.franchiseId(), b.name());
  }
}
