package pt.example.produtosapi;

import org.springframework.boot.Banner.Mode;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;

import pt.example.produtosapi.todos.ProprietiesReader;
import pt.example.produtosapi.todos.TodoValidator;

@SpringBootApplication
@EnableConfigurationProperties
public class ProdutosApiApplication {

	public static void main(String[] args) {
		//SpringApplication.run(ProdutosApiApplication.class, args);
		SpringApplicationBuilder builder = new SpringApplicationBuilder(ProdutosApiApplication.class);
		builder.bannerMode(Mode.OFF);
		builder.profiles("prod", "release");
//		builder.lazyInitialization(true);
		builder.run(args);
		
		ConfigurableApplicationContext applicationContext = builder.context();
//		var z = applicationContext.getBean("produtosRep");
		String na = applicationContext.getEnvironment().getProperty("spring.application.name");
		System.out.println("nome da aplicacao: "+ na);
		TodoValidator valor = applicationContext.getBean(TodoValidator.class);
		valor.imprimirDescricao();
		
		ProprietiesReader prop = applicationContext.getBean(ProprietiesReader.class);
		System.out.println(prop.getValor());
	}

}
