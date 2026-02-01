package com.acme.franchise.api.controller;

import com.acme.franchise.api.dto.FranchiseRequests;
import com.acme.franchise.api.dto.Responses;
import com.acme.franchise.application.usecase.RenameBranchUseCase;
import com.acme.franchise.domain.model.Branch;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/branches")
@Validated
public class BranchController {

  private final RenameBranchUseCase renameBranch;

  public BranchController(RenameBranchUseCase renameBranch) {
    this.renameBranch = renameBranch;
  }

  @PatchMapping("/{branchId}/name")
  public Mono<Responses.BranchResponse> rename(
      @PathVariable("branchId") String branchId,
      @Valid @RequestBody FranchiseRequests.RenameRequest request
  ) {
    return renameBranch.execute(branchId, request.name())
        .map(BranchController::toResponse);
  }

  private static Responses.BranchResponse toResponse(Branch b) {
    return new Responses.BranchResponse(b.id(), b.franchiseId(), b.name());
  }
}
