package com.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "id must not be null")
    private String id;

    @NotEmpty(message = "productId must not be null")
    private String productId;

    @NotEmpty(message = "merchantId must not be null")
    private String merchantId;

    @NotNull(message = "stock must not be null")
    @Min(value = 1, message = "stock must be more than 10 at start")
    private Integer stock;
}
