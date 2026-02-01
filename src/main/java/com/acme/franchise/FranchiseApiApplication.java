package com.acme.franchise;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Franchise API",
        version = "1.0.0",
        description = "Reactive API for managing franchises, branches, and products."
    )
)
public class FranchiseApiApplication {
  public static void main(String[] args) {
    SpringApplication.run(FranchiseApiApplication.class, args);
  }
}
