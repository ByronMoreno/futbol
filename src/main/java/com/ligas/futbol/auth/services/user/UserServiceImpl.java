package com.ligas.futbol.auth.services.user;

import com.ligas.futbol.auth.entities.User;
import com.ligas.futbol.auth.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    /// Seleccionar todos con paginacion
    @Override
    public Page<User> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    /// Guardar o insertar usuario
    @Override
    public User save(User userEntity) {
        return userRepository.save(userEntity);
    }

    /// Buscar por emai,
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
    }

    /// Buscar por id
    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
    }
}
