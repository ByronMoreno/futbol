package com.ligas.futbol.auth.services.roles;

import com.ligas.futbol.auth.entities.Rol;
import com.ligas.futbol.auth.repositories.RolRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
@Transactional
public class RolServiceImpl implements RolService{

    private final RolRepository rolRepository;

    @Override
    public Page<Rol> findAll(Pageable pageable) {
        return rolRepository.findAll(pageable);
    }

    /// Encontrar los roles por id
    @Override
    public Set<Rol> findAllByIds(Set<Long> ids) {

        return new HashSet<>(rolRepository.findAllById(ids));
    }

    /// Guardar un rol
    @Override
    public Rol save(Rol rolEntity) {
        return rolRepository.save(rolEntity);
    }
}
