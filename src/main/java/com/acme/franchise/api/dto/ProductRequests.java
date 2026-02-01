package com.acme.franchise.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public final class ProductRequests {
  private ProductRequests() {}

  public record AddProductRequest(@NotBlank String name, @Min(0) int stock) {}

  public record UpdateStockRequest(@Min(0) int stock) {}

  public record RenameRequest(@NotBlank String name) {}
}
