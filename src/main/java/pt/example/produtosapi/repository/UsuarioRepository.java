package pt.example.produtosapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
	Optional<Usuario> findByLogin(String login);
}
