package com.example.capstone1.Controller;

import com.example.capstone1.ApiResponse.ApiResponse;
import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Service.MerchantService;
import com.example.capstone1.Service.MerchantStockService;
import com.example.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {

    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants() {

        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@Valid @RequestBody Merchant merchant) {

        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id, @Valid @RequestBody Merchant merchant) {

        boolean updated = merchantService.updateMerchant(id, merchant);

        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id) {

        boolean deleted = merchantService.deleteMerchant(id);

        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
    }


    @GetMapping("/credibility/{merchantId}")
    public ResponseEntity<?> getMerchantCredibility(@PathVariable String merchantId) {

        String result = merchantStockService.getMerchantCredibility(merchantId);

        if (result.equals("Merchant not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }

        return ResponseEntity.status(200).body(result);
    }


    @GetMapping("/products/{merchantId}")
    public ResponseEntity<?> getProductsByMerchant(@PathVariable String merchantId) {

        ArrayList<Product> result = merchantStockService.getProductsByMerchant(merchantId, productService);

        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No products found for this merchant"));
        }

        return ResponseEntity.status(200).body(result);
    }

}
