package com.ligas.futbol.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Set;

@Data
public class CreateUserDTO {
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    private PersonDTO person; // opcional

    private Set<Long> roleIds; // opcional
}
