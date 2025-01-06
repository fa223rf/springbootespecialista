package pt.example.produtosapi;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.repository.AutorRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		var context = SpringApplication.run(Application.class, args);
		var autorRe = context.getBean(AutorRepository.class);
		exemploGravarAutor(autorRe);
	}

	public static void exemploGravarAutor(AutorRepository autorRepo) {
		Autor a = new Autor();
		a.setNome("Francisco");
		a.setNacionalidade("Portuguesa");
		a.setDataNascimento(LocalDate.of(1980, 3, 22));
		var autorSalvo = autorRepo.save(a);
		System.out.println("Gravar: " + autorSalvo);
	}
}
