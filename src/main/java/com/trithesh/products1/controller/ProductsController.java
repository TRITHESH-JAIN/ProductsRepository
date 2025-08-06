package com.trithesh.products1.controller;


import com.trithesh.products1.dto.Productsdto;
import com.trithesh.products1.exception.ProductNotFoundException;
import com.trithesh.products1.model.Products;
import com.trithesh.products1.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ProductsController {

    private final ProductService service;

    public ProductsController(@Qualifier("selfProductService") ProductService service) {
        this.service = service;
    }


    @Cacheable(value = "product", key = "#id")
    @GetMapping("/products/{id}")
    public Products getProductsByid(@PathVariable("id") Integer id) throws ProductNotFoundException {
        Products p = service.getProductsByid(id);
        if (p == null) {
            throw new ProductNotFoundException("Product not found");
        }
        return p;
    }

    @GetMapping("/products")
    public List<Products> getAllProducts() throws ProductNotFoundException {
        List<Products> all = service.getAllProducts();
        if (all == null) {
            throw new ProductNotFoundException();
        }
        return all;
    }

    @PostMapping("/products")
    @CachePut(value = "Products", key = "#result.title")
    public Products createProduct(@RequestBody Productsdto dt) {
        if (dt.getDescription() == null) {
            throw new IllegalArgumentException("Description is null");
        }
        return service.createProducts(dt.getTitle(), dt.getImageurl(), dt.getDescription(), dt.getPrice());
    }

    @PostMapping("/products/{id}")
    public Products updateProduct(@PathVariable("id") Integer id, @RequestBody Productsdto dt) {
        if (dt.getTitle() == null) {
            throw new IllegalArgumentException("Title is null");
        }
        if (dt.getImageurl() == null) {
            throw new IllegalArgumentException("Imageurl is null");
        }
        return service.updateProducts(id, dt.getTitle(), dt.getImageurl(), dt.getDescription(), dt.getPrice());
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable("id") Integer id) {
        service.deleteProducts(id);
    }

    @GetMapping("/products/marks")
    public List<Products> getProductsMarks() {
        return service.getProductsGreaterthan60();
    }

    @GetMapping("/products/{pageNo}/{pagesize}")
    public ResponseEntity<Page<Products>> getPaginatedProducts(@PathVariable("pageNo") int pageNo,
                                                               @PathVariable("pagesize") int pageSize) {
        Page<Products> products = service.getPaginatedproducts(pageNo, pageSize);
        return ResponseEntity.ok(products);
    }
}