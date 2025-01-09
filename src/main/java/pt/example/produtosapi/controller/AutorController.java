package pt.example.produtosapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.controller.dto.AutorDTO;

@RestController
@RequestMapping("autores")
public class AutorController {

	@PostMapping
	public ResponseEntity<?> salvar(@RequestBody AutorDTO autor) {
		return new ResponseEntity<String>("Autor gravado: " + autor, HttpStatus.CREATED);
	}
}
