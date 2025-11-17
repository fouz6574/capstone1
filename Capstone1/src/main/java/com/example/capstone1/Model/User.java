package com.example.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "id must not be null")
    private String id;

    @NotEmpty(message = "username must not be empty")
    private String username;

    @NotEmpty(message = "password must not be empty")
    @Size(min = 6, message = "password must be more than 6 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "password must contain letters and digits")
    private String password;

    @NotEmpty(message = "email must not be empty")
    @Email(message = "must provide valid email")
    private String email;

    @NotEmpty(message = "role must not be empty")
    @Pattern(regexp = "^(Admin|Customer)$", message = "role must be Admin or Customer")
    private String role;

    @NotNull(message = "balance must not be null")
    private Double balance;
}
