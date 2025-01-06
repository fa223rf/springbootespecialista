package pt.example.produtosapi.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;

@SpringBootTest
class LivroRepositoryTest {

	@Autowired
	LivroRepository livroRep;

	@Autowired
	AutorRepository autorRep;
	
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

}
