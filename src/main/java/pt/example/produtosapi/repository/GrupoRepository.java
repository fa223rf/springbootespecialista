package pt.example.produtosapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Grupo;

public interface GrupoRepository extends JpaRepository<Grupo, String> {
	Optional<Grupo> findByNome(String nome);
}
