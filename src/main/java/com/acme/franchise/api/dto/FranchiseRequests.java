package com.acme.franchise.api.dto;

import jakarta.validation.constraints.NotBlank;

public final class FranchiseRequests {
  private FranchiseRequests() {}

  public record CreateFranchiseRequest(@NotBlank String name) {}

  public record AddBranchRequest(@NotBlank String name) {}

  public record RenameRequest(@NotBlank String name) {}
}
