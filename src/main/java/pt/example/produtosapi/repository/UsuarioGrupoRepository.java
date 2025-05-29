package pt.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.UsuarioGrupo;

public interface UsuarioGrupoRepository extends JpaRepository<UsuarioGrupo, String> {

}
