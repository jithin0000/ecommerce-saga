package org.jithin.product.catalogue.infrastructure.web;

import jakarta.persistence.EntityNotFoundException;
import org.jithin.product.catalogue.core.application.port.ProductService;
import org.jithin.product.catalogue.core.domain.models.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    ResponseEntity<?> createProduct(@RequestBody  CreateProductRecord requestBody)
    {
        Product product = productService.createProduct(
                requestBody.name(),
                requestBody.description(),
                requestBody.price());
        return ResponseEntity.ok(product);
    }

    @GetMapping("/{id}")
    ResponseEntity<?> getProduct(@PathVariable String id)
    {
        return productService.getProduct(UUID.fromString(id))
                .map(ResponseEntity::ok)
                .orElseThrow(()-> new EntityNotFoundException("no entity found with this id "+id));
    }





}
