package com.ligas.futbol.campeonatos;

import com.ligas.futbol.categorias.Categoria;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CampeonatoServiceImpl implements CampeonatoService {
    //Inyeccion de dependencias
    private final CampeonatoRepository campeonatoRepository;

    @Override
    public List<Campeonato> findAll(){
        return campeonatoRepository.findAll();
    }
}
