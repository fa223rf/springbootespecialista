package pt.example.produtosapi.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;

@SpringBootTest
class AutorRepositoryTest {

	@Autowired
	AutorRepository autorRep;
	@Autowired
	LivroRepository livroRep;
	
	@Test
	void salvarAutor() {
		Autor a = new Autor();
		a.setNome("Maria");
		a.setNacionalidade("Basileira");
		a.setDataNascimento(LocalDate.of(1982, 4, 25));
		var autorSalvo = autorRep.save(a);
		System.out.println("Gravar: " + autorSalvo);
	}
	
	@Test
	void listarAutores() {
		List<Autor> autores = autorRep.findAll();
		autores.forEach(System.out::println);
	}
	
	@Test
	@Transactional
	void buscarAutorPeloId() {
		Optional<Autor> a = autorRep.findById(UUID.fromString("ce6c9dbf-b1d3-4a58-8ba3-f3ae5ebef1dd"));
		if (a.isPresent()) {
			System.out.println(a.get().getLivros().size());
			System.out.println(a.get());
		}
	}
	
	@Test
	void gravarAutorComLivrosTest() {
		Autor a = new Autor();
		a.setNome("Leonardo Ferreira");
		a.setNacionalidade("Basileiro");
		a.setDataNascimento(LocalDate.of(1985, 6, 12));
		a.setLivros(new ArrayList<>());
		
		Livro l1 = new Livro();
		l1.setIsbn("560-88-4445-53");
		l1.setDataPublicacao(LocalDate.of(2001, 4, 4));
		l1.setPreco(BigDecimal.valueOf(11.3));
		l1.setGenero(GeneroLivro.CIENCIA);
		l1.setTitulo("Java5");
		l1.setAutor(a);
		a.getLivros().add(l1);
		
		Livro l2 = new Livro();
		l2.setIsbn("560-89-5315-53");
		l2.setDataPublicacao(LocalDate.of(2002, 10, 2));
		l2.setPreco(BigDecimal.valueOf(12.5));
		l2.setGenero(GeneroLivro.CIENCIA);
		l2.setTitulo("Java6");
		l2.setAutor(a);
		a.getLivros().add(l2);
		
		autorRep.save(a);
		//livroRep.saveAll(a.getLivros());
	}
	
	@Test
	void buscarLivrosDoAutor() {
		Autor a = autorRep.findById(UUID.fromString("ce6c9dbf-b1d3-4a58-8ba3-f3ae5ebef1dd")).get();
		List<Livro> livros = livroRep.findByAutor(a);
		a.setLivros(livros);
		a.getLivros().forEach(System.out::println);
	}
	
	@Test
	void verificarAutor() {
		Autor a = new Autor();
		a.setNome("Autor 6");
		a.setDataNascimento(LocalDate.of(1989, 3, 12));
		a.setNacionalidade("Portuguesa");
		boolean existeAutor = autorRep.existsByNomeAndDataNascimentoAndNacionalidade(a.getNome(), a.getDataNascimento(), a.getNacionalidade());
		System.out.println(existeAutor ? "Autor existe" : "Autor não exite");
	}
}
