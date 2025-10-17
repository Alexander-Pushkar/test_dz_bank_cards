package com.example.bankcards.dto.auth;

import com.example.bankcards.entity.RoleName;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Set;

@Data
@AllArgsConstructor

public class RegisterRequest {
    @NotBlank @Size(min = 3, max = 50)
    private String username;

    @NotBlank @Size(min = 6)
    private String password;

    @NotNull private Set<RoleName> roles;
}

