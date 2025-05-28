package pt.example.produtosapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.repository.Clientes;

@SpringBootApplication
public class ProdutosApiApplication extends SpringBootServletInitializer implements CommandLineRunner {

	@Autowired
	private Clientes cliRep;
	
	public static void main(String[] args) {
		SpringApplication.run(ProdutosApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Pageable pageable = PageRequest.of(0, 2);
		Cliente c = new Cliente();
		c.setNome("Daniel");
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreCase().withStringMatcher(StringMatcher.CONTAINING);
		Example<Cliente> example = Example.of(c, matcher);

		Specification<Cliente> spcs = Specification.where((root, q, cb) -> cb.conjunction());
		if (StringUtils.hasText(c.getNome()))
			spcs = spcs.and((root, q, cb) -> cb.equal(root.get("nome"), "Francisco"));
		cliRep.findAll(spcs)
		.forEach(System.out::println);
		
		cliRep.findProjection().stream().map( p -> {
			Cliente cc = new Cliente();
			cc.setId(p.getId());
			cc.setNome(p.getName());
			return cc;
		}).forEach(System.out::println);
	}


}
