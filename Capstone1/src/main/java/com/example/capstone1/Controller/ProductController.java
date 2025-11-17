package com.example.capstone1.Controller;

import com.example.capstone1.ApiResponse.ApiResponse;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts() {
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product) {

        productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id,
                                           @Valid @RequestBody Product product) {

        boolean updated = productService.updateProduct(id, product);

        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {

        boolean deleted = productService.deleteProduct(id);

        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
    }


    @GetMapping("/by-budget/{budget}")
    public ResponseEntity<?> getProductsByBudget(@PathVariable double budget) {

        ArrayList<Product> result = productService.getProductsByBudget(budget);

        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No products found within this budget"));
        }

        return ResponseEntity.status(200).body(result);
    }


    @GetMapping("/by-category/{categoryId}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String categoryId) {

        ArrayList<Product> result = productService.getProductsByCategory(categoryId);

        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No products found for this category"));
        }

        return ResponseEntity.status(200).body(result);
    }


    @GetMapping("/sort/price")
    public ResponseEntity<?> getProductsSortedByPrice() {

        ArrayList<Product> result = productService.getProductsSortedByPrice();

        return ResponseEntity.status(200).body(result);
    }

}
