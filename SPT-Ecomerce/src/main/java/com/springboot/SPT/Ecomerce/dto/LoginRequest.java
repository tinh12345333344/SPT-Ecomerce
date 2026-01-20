package com.springboot.SPT.Ecomerce.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class LoginRequest
{
    @NotBlank(message = " email is required")
    private String email;

    @NotBlank(message = " Password is required")
    private String password;
}
