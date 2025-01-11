package pt.example.produtosapi.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, UUID> {

	List<Autor> findByNome(String nome);
	List<Autor> findByNacionalidade(String nacion);
	List<Autor> findByNomeAndNacionalidade(String nome, String nacion);
	
	Optional<Autor> findByNomeAndDataNascimentoAndNacionalidade(String nome, LocalDate dataNas, String nacion);
	boolean existsByNomeAndDataNascimentoAndNacionalidade(String nome, LocalDate dataNas, String nacion);
}
