package com.ligas.futbol.campeonatos;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/campeonatos")
@CrossOrigin
@RequiredArgsConstructor
public class CampeonatoController {
    //Inyeccion de dependencias
    private final CampeonatoRepository campeonatoRepository;

    //Select all
    @GetMapping()
    public ResponseEntity<List<Campeonato>> findAll() {
        return ResponseEntity.ok(campeonatoRepository.findAll());
    }
}
