package br.com.fiap.calorias.repository;

import br.com.fiap.calorias.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Query derivada: o Spring monta o SELECT a partir do nome do método
    Optional<Usuario> findByEmail(String email);

}