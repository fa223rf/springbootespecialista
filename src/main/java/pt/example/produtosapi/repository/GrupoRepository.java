package pt.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Grupo;

public interface GrupoRepository extends JpaRepository<Grupo, String> {

}
