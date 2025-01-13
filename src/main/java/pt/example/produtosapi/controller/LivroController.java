package pt.example.produtosapi.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.RegistoLivroDTO;
import pt.example.produtosapi.controller.dto.ResultadoPesquisaLivroDTO;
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
	
	@GetMapping("{id}")
	public ResponseEntity<ResultadoPesquisaLivroDTO> obterDetalhes(@PathVariable String id) {
		Optional<ResultadoPesquisaLivroDTO> resul = service.obterLivro(UUID.fromString(id)).map(mapper::toDto);
		return ResponseEntity.of(resul);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> apagarLivro(@PathVariable String id) {
		return service.obterLivro(UUID.fromString(id))
				.map(livro -> {
					service.apagarLivro(livro);
					return ResponseEntity.noContent().build();
				})
				.orElse(ResponseEntity.notFound().build());
	}
}
