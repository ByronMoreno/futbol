package com.ligas.futbol.auth.repositories;

import com.ligas.futbol.auth.entities.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Long> {
}
