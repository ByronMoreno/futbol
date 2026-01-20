package com.ligas.futbol.auth.controllers;

import com.ligas.futbol.auth.dto.CreateUserDTO;
import com.ligas.futbol.auth.entities.User;
import com.ligas.futbol.auth.facade.UserFacade;
import com.ligas.futbol.auth.services.user.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/// Formas de paginar
/// http://localhost:8080/users?page=0&size=5&sort=id,desc
/// http://localhost:8080/users?page=0&size=5&sort=createdAt,desc
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/users")
@CrossOrigin
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserFacade userFacade;

    /// Consultar todos con paginacion
    @GetMapping
    public Page<User> getAllUsers(Pageable pageable) {
        return userService.findAll(pageable);
    }

    /// Guardar un registro a nivel profesional
    @PostMapping
    public ResponseEntity<User> addUser(@Valid @RequestBody CreateUserDTO createUserDTO) {
        User user = userFacade.createUser(createUserDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }
}
