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
		System.out.println("-------------------------------------");
		return args -> {
			cl.salvar(new Cliente(11, "Francisco F"));
			cl.salvar(new Cliente(22, "Ines Santos"));
			cl.obterTodos().forEach(c -> {
				c.setNome(c.getNome() + " autualizado");
				cl.actualizar(c);
			});
			cl.pequisaPeloNome("nes").forEach(System.out::println);
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(ProdutosApiApplication.class, args);
	}

}
