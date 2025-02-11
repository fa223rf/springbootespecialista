package pt.example.produtosapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.repository.Clientes;

@SpringBootApplication
public class ProdutosApiApplication {
	
	@Bean
	public CommandLineRunner init(@Autowired Clientes cl) {
		return args -> {
			cl.save(new Cliente("Francisco F"));
			cl.save(new Cliente("Ines Santos"));
			boolean s = cl.existsByNome("Francisco");
			System.out.println(s);
			cl.findByNomeLike("cisco").forEach(System.out::println);
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(ProdutosApiApplication.class, args);
	}

}
