package com.ligas.futbol.auth.controllers;

import com.ligas.futbol.auth.dto.jwt.JwtResponse;
import com.ligas.futbol.auth.dto.jwt.LoginDTO;
import com.ligas.futbol.auth.entities.User;
import com.ligas.futbol.auth.providers.jwt.JwtProvider;
import com.ligas.futbol.auth.services.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginDTO loginDTO) {
        User user = userService.findByEmail(loginDTO.getEmail());

        if(!passwordEncoder.matches(loginDTO.getPassword(), user.getPasswordHash())){
            throw new RuntimeException("Credenciales incorrecas");
        }

        String token = jwtProvider.generateToken(user.getId());
        return new JwtResponse(token);
    }
}
