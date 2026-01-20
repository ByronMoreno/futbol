package com.ligas.futbol.auth.dto.jwt;

import lombok.Data;

@Data
public class LoginDTO {
    private String email;
    private String password;
}
