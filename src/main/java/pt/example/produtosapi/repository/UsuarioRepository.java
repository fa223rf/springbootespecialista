package pt.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

}
