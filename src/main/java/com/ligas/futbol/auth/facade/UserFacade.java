package com.ligas.futbol.auth.facade;

import com.ligas.futbol.auth.dto.CreateUserDTO;
import com.ligas.futbol.auth.entities.Person;
import com.ligas.futbol.auth.entities.Rol;
import com.ligas.futbol.auth.entities.User;
import com.ligas.futbol.auth.services.roles.RolService;
import com.ligas.futbol.auth.services.user.UserService;
import com.ligas.futbol.common.emun.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserFacade {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final RolService rolService;

    public User createUser(CreateUserDTO createUserDTO) {
        User user = new User();
        user.setEmail(createUserDTO.getEmail());
        user.setPasswordHash(passwordEncoder.encode(createUserDTO.getPassword()));
        user.setStatus(Status.ACTIVE);

        /// Person (solo si viene)
        if(createUserDTO.getPerson() != null){
            Person person = new Person();
            person.setName(createUserDTO.getPerson().getNombres());
            person.setLastName(createUserDTO.getPerson().getApellidos());
            person.setDni(createUserDTO.getPerson().getCedula());
            user.setPerson(person);
        }

        /// ROLES (solo si viene)
        if(createUserDTO.getRoleIds() != null && !createUserDTO.getRoleIds().isEmpty()){
            Set<Rol> roles = rolService.findAllByIds(createUserDTO.getRoleIds());
            user.setRoles(roles);
        }
        return userService.save(user);
    }
}
