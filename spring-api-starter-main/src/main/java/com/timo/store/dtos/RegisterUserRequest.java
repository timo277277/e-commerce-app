package com.timo.store.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name is 255 characters at least")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email mush be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 7, max = 20, message = "Password mush be between 7 to 20 characters")
    private String password;
}
