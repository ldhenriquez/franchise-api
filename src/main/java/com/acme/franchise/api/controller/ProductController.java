package com.acme.franchise.api.controller;

import com.acme.franchise.api.dto.ProductRequests;
import com.acme.franchise.api.dto.Responses;
import com.acme.franchise.application.usecase.AddProductUseCase;
import com.acme.franchise.application.usecase.DeleteProductFromBranchUseCase;
import com.acme.franchise.application.usecase.RenameProductUseCase;
import com.acme.franchise.application.usecase.UpdateProductStockUseCase;
import com.acme.franchise.domain.model.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@Validated
public class ProductController {

  private final AddProductUseCase addProduct;
  private final DeleteProductFromBranchUseCase deleteProductFromBranch;
  private final UpdateProductStockUseCase updateProductStock;
  private final RenameProductUseCase renameProduct;

  public ProductController(
      AddProductUseCase addProduct,
      DeleteProductFromBranchUseCase deleteProductFromBranch,
      UpdateProductStockUseCase updateProductStock,
      RenameProductUseCase renameProduct
  ) {
    this.addProduct = addProduct;
    this.deleteProductFromBranch = deleteProductFromBranch;
    this.updateProductStock = updateProductStock;
    this.renameProduct = renameProduct;
  }

  @PostMapping("/api/branches/{branchId}/products")
  @ResponseStatus(HttpStatus.CREATED)
  public Mono<Responses.ProductResponse> addProduct(
      @PathVariable("branchId") String branchId,
      @Valid @RequestBody ProductRequests.AddProductRequest request
  ) {
    return addProduct.execute(branchId, request.name(), request.stock())
        .map(ProductController::toResponse);
  }

  @DeleteMapping("/api/branches/{branchId}/products/{productId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public Mono<Void> deleteProduct(
      @PathVariable("branchId") String branchId,
      @PathVariable("productId") String productId
  ) {
    return deleteProductFromBranch.execute(branchId, productId);
  }

  @PatchMapping("/api/products/{productId}/stock")
  public Mono<Responses.ProductResponse> updateStock(
      @PathVariable("productId") String productId,
      @Valid @RequestBody ProductRequests.UpdateStockRequest request
  ) {
    return updateProductStock.execute(productId, request.stock())
        .map(ProductController::toResponse);
  }

  @PatchMapping("/api/products/{productId}/name")
  public Mono<Responses.ProductResponse> rename(
      @PathVariable("productId") String productId,
      @Valid @RequestBody ProductRequests.RenameRequest request
  ) {
    return renameProduct.execute(productId, request.name())
        .map(ProductController::toResponse);
  }

  private static Responses.ProductResponse toResponse(Product p) {
    return new Responses.ProductResponse(p.id(), p.branchId(), p.name(), p.stock());
  }
}
