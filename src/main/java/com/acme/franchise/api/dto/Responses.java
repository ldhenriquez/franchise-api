package com.acme.franchise.api.dto;

public final class Responses {
  private Responses() {}

  public record FranchiseResponse(String id, String name) {}

  public record BranchResponse(String id, String franchiseId, String name) {}

  public record ProductResponse(String id, String branchId, String name, int stock) {}

  public record MaxStockProductResponse(
      String branchId,
      String branchName,
      String productId,
      String productName,
      int stock
  ) {}
}
