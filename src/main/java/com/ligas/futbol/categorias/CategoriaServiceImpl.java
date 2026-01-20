package com.ligas.futbol.categorias;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    //Inyeccion de dependecias
    private final CategoriaRepository categoriaRepository;

    //Buscar todos
    @Override
    public List<Categoria> findAll(){
        return categoriaRepository.findAll();
    }
}
