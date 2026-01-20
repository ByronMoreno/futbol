package com.ligas.futbol.auth.services.roles;

import com.ligas.futbol.auth.entities.Rol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public interface RolService {
    /// Obtener todos los roles
    public Page<Rol> findAll(Pageable pageable);

    /// Encontrar los roles por id
    public Set<Rol> findAllByIds(Set<Long> ids);

    /// Insertar un registro (ROLE)
    public Rol save(Rol rolEntity);
}
