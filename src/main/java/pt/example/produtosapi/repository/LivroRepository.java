package pt.example.produtosapi.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;

/**
 * @see LivroRepositoryTest
 */
public interface LivroRepository extends JpaRepository<Livro, UUID>, JpaSpecificationExecutor<Livro> {
	List<Livro> findByAutor(Autor a);
	List<Livro> findByTitulo(String t);
	Optional<Livro> findByIsbn(String isbn);
	List<Livro> findByTituloAndPreco(String ti, BigDecimal pre);
	
	@Query("select a from Livro l join l.autor a")
	List<Autor> listarAutoresComLivros();
	
	@Query("""
			select distinct l.genero
			from Livro l join l.autor a
			where a.nacionalidade like 'Basile%'
			""")
	Set<GeneroLivro> listarGenerosDeAutoresBrasileiros();
	
	@Query("select L from Livro L where L.genero = :genero order by :propOrder")
	List<Livro> encontrarPeloGenero(@Param("genero") GeneroLivro genero, @Param("propOrder") String proriedadeOrdenar);
	
	@Query("select L from Livro L where L.genero = ?1 order by ?2")
	List<Livro> encontrarPeloGeneroPositional(GeneroLivro genero, String proriedadeOrdenar);
	
	@Modifying
	@Transactional
	@Query("delete from Livro where genero=?1")
	void deletebyGenero(GeneroLivro genero);
	
	@Modifying
	@Transactional
	@Query("update Livro set dataPublicacao=?1")
	void updateDataPublicacao(LocalDate dPub);
	
	boolean existsByAutor(Autor autor);
}
