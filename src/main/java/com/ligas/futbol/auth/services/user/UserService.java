package com.ligas.futbol.auth.services.user;

import com.ligas.futbol.auth.entities.User;
import com.ligas.futbol.auth.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public interface UserService {
    /// Obtener todos y paginar
    public Page<User> findAll(Pageable pageable);

    /// Insertar un registro (USUARIO)
    public User save(User userEntity);

    /// Buscar por email
    public User findByEmail(String email);

    /// Buscar por id
    public User findById(Long id);

}
