package pt.example.produtosapi.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import pt.example.produtosapi.controller.dto.AutorDTO;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.service.AutorService;

@RestController
@RequestMapping("autores")
public class AutorController {

	private final AutorService autorSrv;
	
	public AutorController(AutorService autorSrv) {
		this.autorSrv = autorSrv;
	}

	@PostMapping
	public ResponseEntity<Void> salvar(@RequestBody AutorDTO autor) {
		Autor autorEntidade = autor.mapearParaAutor();
		autorSrv.salvar(autorEntidade);

		// http://localhost:8080/autores/15d7ea9d-36b4-4f99-8b5b-921264f191ce
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
				.buildAndExpand(autorEntidade.getId()).toUri();
		
		return ResponseEntity.created(location).build();
	}
}
