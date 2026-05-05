package com.springboot.SPT.Ecomerce.controller;

import com.springboot.SPT.Ecomerce.dto.Response;
import com.springboot.SPT.Ecomerce.entity.Category;
import com.springboot.SPT.Ecomerce.entity.Product;
import com.springboot.SPT.Ecomerce.mapper.EntityDtoMapper;
import com.springboot.SPT.Ecomerce.respository.CategoryRepository;
import com.springboot.SPT.Ecomerce.respository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PublicController {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final EntityDtoMapper mapper;

    @GetMapping("/categories")
    public ResponseEntity<Response> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        Response response = Response.builder()
                .status(200)
                .message("Success")
                .categoryList(categories.stream().map(mapper::mapCategoryToDtoBasic).collect(Collectors.toList()))
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products")
    public ResponseEntity<Response> getAllProducts(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String searchKey
    ) {
        List<Product> products;
        
        if (categoryId != null) {
            products = productRepository.findByCategoryId(categoryId);
        } else if (searchKey != null && !searchKey.isEmpty()) {
            products = productRepository.findByNameOrDescriptionContaining(searchKey, searchKey);
        } else {
            products = productRepository.findAll();
        }

        Response response = Response.builder()
                .status(200)
                .message("Success")
                .productList(products.stream().map(mapper::mapProductToDtoBasic).collect(Collectors.toList()))
                .build();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/products/{id}")
    public ResponseEntity<Response> getProductById(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.status(404).body(Response.builder().status(404).message("Product not found").build());
        }
        Response response = Response.builder()
                .status(200)
                .message("Success")
                .product(mapper.mapProductToDtoBasic(product))
                .build();
        return ResponseEntity.ok(response);
    }
}
