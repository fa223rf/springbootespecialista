package pt.example.produtosapi.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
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
import pt.example.produtosapi.service.TansacaoService;

@SpringBootTest
class LivroRepositoryTest {

	@Autowired
	LivroRepository livroRep;

	@Autowired
	AutorRepository autorRep;
	
	@Autowired
	TansacaoService service;
	
	@Test
	void gravarLivroTest() {
		Livro l = new Livro();
		l.setIsbn("560-22-4445-55");
		l.setDataPublicacao(LocalDate.of(2020, 1, 4));
		l.setPreco(BigDecimal.valueOf(40.3));
		l.setGenero(GeneroLivro.BIOGRAFIA);
		l.setTitulo("Java 11");
		Autor a = autorRep.findById(UUID.fromString("b1c95b9d-0850-4f34-93c0-dab1b5118a68")).orElse(null);
		l.setAutor(a);
		livroRep.save(l);
	}

	@Test
	void gravarLivroCascadeTest() {
		Livro l = new Livro();
		l.setIsbn("560-77-4445-55");
		l.setDataPublicacao(LocalDate.of(2021, 2, 4));
		l.setPreco(BigDecimal.valueOf(20.3));
		l.setGenero(GeneroLivro.CIENCIA);
		l.setTitulo("Java 11");

		Autor a = new Autor();
		a.setNome("Ruben");
		a.setNacionalidade("Basileiro");
		a.setDataNascimento(LocalDate.of(1982, 10, 2));
		l.setAutor(a);

		livroRep.save(l);
	}

	@Test
	void alterarAutorDoLivroTest() {
		Livro livroAtualizar = livroRep.findById(UUID.fromString("04ffaa7b-ef36-42bb-8d3c-914fb8b7d425")).get();
		Autor novoAutor = autorRep.findById(UUID.fromString("b1c95b9d-0850-4f34-93c0-dab1b5118a68")).get();
		livroAtualizar.setAutor(novoAutor);
		livroAtualizar.setTitulo("Programacao funcional");
		livroRep.save(livroAtualizar);
	}
	
	@Test
	@Transactional
	void buscarLivroTest() {
		//com o Lazy apenas seleciona o livro, nao tem Join com o Autor
		Livro livro = livroRep.findById(UUID.fromString("04ffaa7b-ef36-42bb-8d3c-914fb8b7d425")).get();
		System.out.println(livro.getTitulo());
		System.out.println(livro.getAutor().getNome()); //usar o @Transactional para evitar LazyInitializationException, tem select no Autor
	}

	@Test
	void buscarPeloTitulo() {
		List<Livro> livros = livroRep.findByTitulo("Java7");
		livros.forEach(System.out::println);
	}
	
	@Test
	void buscarPeloIsbn() {
		Optional<Livro> livro = livroRep.findByIsbn("560-77-4445-55");
		livro.ifPresent(System.out::println);
	}
	
	@Test
	void buscarPeloTituloEPreco() {
		List<Livro> livros = livroRep.findByTituloAndPreco("Java6", BigDecimal.valueOf(12.5));
		livros.forEach(System.out::println);
	}

	@Test
	void listarAutoresComLivros() {
		var autores = livroRep.listarAutoresComLivros();
		autores.forEach(System.out::println);
	}
	
	@Test
	void listarGeneros() {
		var generos = livroRep.listarGenerosDeAutoresBrasileiros();
		generos.forEach(System.out::println);
	}
	
	@Test
	void encontrarLivrosPeloGenero() {
		var livros = livroRep.encontrarPeloGeneroPositional(GeneroLivro.CIENCIA, "L.preco");
		livros.forEach(System.out::println);
	}
	
	@Test
	void atualizarLivro() {
		livroRep.updateDataPublicacao(LocalDate.of(2000, 1, 2));
	}
	
	@Test
	void transacaoSimples() {
		service.executar();
	}
	
	@Test
	void transacaoManaged() {
		service.atualizarSemSave();
	}
}
