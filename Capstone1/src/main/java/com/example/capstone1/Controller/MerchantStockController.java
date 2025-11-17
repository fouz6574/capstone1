package com.example.capstone1.Controller;
import com.example.capstone1.ApiResponse.ApiResponse;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Service.MerchantService;
import com.example.capstone1.Service.MerchantStockService;
import com.example.capstone1.Service.ProductService;
import com.example.capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant-stock")
public class MerchantStockController {

    private final MerchantStockService merchantStockService;
    private final UserService userService;
    private final ProductService productService;
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks() {

        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@Valid @RequestBody MerchantStock merchantStock) {

        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @Valid @RequestBody MerchantStock merchantStock) {

        boolean updated = merchantStockService.updateMerchantStock(id, merchantStock);

        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {

        boolean deleted = merchantStockService.deleteMerchantStock(id);

        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }

    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount) {

        boolean added = merchantStockService.addStock(productId, merchantId, amount);

        if (added) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock added successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock not found"));
    }



    @PutMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

        String result = merchantStockService.buyProduct(userId, productId, merchantId, userService, productService);

        switch (result) {

            case "Success":
                return ResponseEntity.status(200).body(new ApiResponse("Product bought successfully"));

            case "User not found":
                return ResponseEntity.status(400).body(new ApiResponse("User ID is incorrect"));

            case "Product not found":
                return ResponseEntity.status(400).body(new ApiResponse("Product ID is incorrect"));

            case "Merchant stock not found":
                return ResponseEntity.status(400).body(new ApiResponse("Merchant does not sell this product"));

            case "Out of stock":
                return ResponseEntity.status(400).body(new ApiResponse("Product is out of stock"));

            case "Insufficient balance":
                return ResponseEntity.status(400).body(new ApiResponse("User balance is not enough"));
            default:
                return ResponseEntity.status(400).body(new ApiResponse("something went wrong "));
        }
    }

    @GetMapping("/compare/{productId}")
    public ResponseEntity<?> compareMerchants(@PathVariable String productId) {
        ArrayList<String> result = merchantStockService.compareMerchantsSimple(productId, productService);
        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found or no merchants sell it"));
        }
        return ResponseEntity.status(200).body(result);
    }



    @PutMapping("/freeze/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> freezeProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {
        String result = merchantStockService.freezeProduct(userId, productId, merchantId, userService, productService, merchantService);

        if (result.equals("Frozen successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Frozen successfully"));
        }

        if (result.equals("User not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }

        if (result.equals("Product not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }

        if (result.equals("Merchant not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }

        if (result.equals("Out of stock")) {
            return ResponseEntity.status(400).body(new ApiResponse("Out of stock"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
    }


    @PutMapping("/unfreeze/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> unfreezeProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

        String result = merchantStockService.unfreezeProduct(
                userId, productId, merchantId,
                userService, productService, merchantService
        );

        if (result.equals("Unfrozen successfully")) {
            return ResponseEntity.status(200).body(new ApiResponse("Unfrozen successfully"));
        }

        if (result.equals("User not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }

        if (result.equals("Product not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }

        if (result.equals("Merchant not found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
    }

    @PostMapping("/shared-cart/{user1}/{user2}")
    public ResponseEntity<?> createSharedCart(@PathVariable String user1, @PathVariable String user2, @RequestBody ArrayList<String> productIds) {

        Object result = merchantStockService.createSharedCart(user1, user2, productIds, userService, productService
        );

        if (result instanceof String) {

            String msg = (String) result;

            if (msg.equals("User 1 not found")) {
                return ResponseEntity.status(400).body(new ApiResponse("User 1 not found"));
            }

            if (msg.equals("User 2 not found")) {
                return ResponseEntity.status(400).body(new ApiResponse("User 2 not found"));
            }

            if (msg.equals("Invalid product in list")) {
                return ResponseEntity.status(400).body(new ApiResponse("Invalid product in list"));
            }

            return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
        }

        return ResponseEntity.status(200).body(result);
    }

}
