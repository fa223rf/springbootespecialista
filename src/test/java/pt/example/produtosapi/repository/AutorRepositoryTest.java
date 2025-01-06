package pt.example.produtosapi.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import pt.example.produtosapi.model.Autor;

@SpringBootTest
class AutorRepositoryTest {

	@Autowired
	AutorRepository autorRep;
	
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
	void buscarAutorPeloId() {
		Optional<Autor> a = autorRep.findById(UUID.fromString("b1c95b9d-0850-4f34-93c0-dab1b5118a68"));
		if (a.isPresent())  
			System.out.println(a.get());
	}
}
