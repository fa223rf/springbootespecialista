package pt.example.produtosapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.RegistoLivroDTO;
import pt.example.produtosapi.controller.mappers.LivroMapper;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.service.LivroService;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
public class LivroController implements GenericController {

	private final LivroService service;
	private final LivroMapper mapper;
	
	@PostMapping
	public ResponseEntity<Void> gravarLivro(@RequestBody @Valid RegistoLivroDTO livroDto) {
		Livro livro = mapper.toEntity(livroDto);
		service.gravar(livro);
		return ResponseEntity.created(gerarHeaderLocation(livro.getId())).build();
	}
}
