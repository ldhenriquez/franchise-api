package com.acme.franchise.infrastructure.persistence.adapter;

import com.acme.franchise.application.port.ProductRepositoryPort;
import com.acme.franchise.domain.model.Product;
import com.acme.franchise.infrastructure.persistence.document.ProductDocument;
import com.acme.franchise.infrastructure.persistence.repository.ProductMongoRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

  private final ProductMongoRepository repository;

  public ProductRepositoryAdapter(ProductMongoRepository repository) {
    this.repository = repository;
  }

  @Override
  public Mono<Product> save(Product product) {
    ProductDocument doc = new ProductDocument(product.id(), product.branchId(), product.name(), product.stock());
    return repository.save(doc).map(ProductRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Product> findById(String id) {
    return repository.findById(id).map(ProductRepositoryAdapter::toDomain);
  }

  @Override
  public Flux<Product> findByBranchId(String branchId) {
    return repository.findByBranchId(branchId).map(ProductRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Void> deleteById(String id) {
    return repository.deleteById(id);
  }

  @Override
  public Mono<Product> updateStock(String id, int newStock) {
    return repository.findById(id)
        .flatMap(doc -> {
          doc.setStock(newStock);
          return repository.save(doc);
        })
        .map(ProductRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Product> rename(String id, String newName) {
    return repository.findById(id)
        .flatMap(doc -> {
          doc.setName(newName);
          return repository.save(doc);
        })
        .map(ProductRepositoryAdapter::toDomain);
  }

  @Override
  public Mono<Product> findTopByBranchIdOrderByStockDesc(String branchId) {
    return repository.findFirstByBranchIdOrderByStockDesc(branchId).map(ProductRepositoryAdapter::toDomain);
  }

  private static Product toDomain(ProductDocument doc) {
    return new Product(doc.getId(), doc.getBranchId(), doc.getName(), doc.getStock());
  }
}
