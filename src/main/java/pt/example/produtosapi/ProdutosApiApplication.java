package pt.example.produtosapi;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.model.Pedido;
import pt.example.produtosapi.repository.Clientes;
import pt.example.produtosapi.repository.Pedidos;

@SpringBootApplication
public class ProdutosApiApplication {
	
	@Bean
	public CommandLineRunner init(@Autowired Clientes cl, @Autowired Pedidos ppd) {
		Cliente f = new Cliente("Francisco F");
		Pedido p = new Pedido();
		p.setCliente(f);
		p.setTotal(BigDecimal.valueOf(100));
		p.setDataPedido(LocalDate.now());
		return args -> {
			cl.save(f);
			ppd.save(p);
//			Cliente ff = cl.findByIdFetchPedidos(f.getId());
			ppd.findByCliente(f).forEach(System.out::println);
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(ProdutosApiApplication.class, args);
	}

}
