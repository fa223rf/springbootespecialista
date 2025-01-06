package pt.example.produtosapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, UUID> {

}
