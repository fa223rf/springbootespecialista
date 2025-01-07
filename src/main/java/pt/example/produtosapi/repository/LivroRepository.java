package pt.example.produtosapi.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
	List<Livro> findByAutor(Autor a);
}
