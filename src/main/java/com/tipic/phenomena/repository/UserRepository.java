package com.tipic.phenomena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tipic.phenomena.model.User; // <-- ESTA LÍNEA ES LA QUE FALTA O ESTÁ MAL
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {
// Spring crea automáticamente la consulta SQL para buscar por nombre de usuario
    Optional<User> findByUsername(String username);


}
