package br.com.api.security.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import br.com.api.security.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
}
