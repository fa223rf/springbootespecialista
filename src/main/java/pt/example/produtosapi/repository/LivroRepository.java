package pt.example.produtosapi.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
	List<Livro> findByAutor(Autor a);
	List<Livro> findByTitulo(String t);
	Optional<Livro> findByIsbn(String isbn);
	List<Livro> findByTituloAndPreco(String ti, BigDecimal pre);
}
