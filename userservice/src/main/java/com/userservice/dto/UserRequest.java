package com.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "name cannot exceed 100 characters")
        String  name,

        @NotBlank(message = "Email is required")
        @Email(message = "please provide a valid email")
        @Size(max = 150, message = "email cannot exceed 150 char")
        String email,

        @Size(max = 10, message = "phone number cannot exceed 10 char")
        String phone
) {


}
