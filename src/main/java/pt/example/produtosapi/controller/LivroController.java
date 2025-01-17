package pt.example.produtosapi.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.RegistoLivroDTO;
import pt.example.produtosapi.controller.dto.ResultadoPesquisaLivroDTO;
import pt.example.produtosapi.controller.mappers.LivroMapper;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.service.LivroService;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('GERENTE', 'OPERADOR')")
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

	@GetMapping
	public ResponseEntity<Page<ResultadoPesquisaLivroDTO>> pesquisa(
			@RequestParam(value = "isbn", required = false)
			String isbn,
			@RequestParam(value = "titulo", required = false)
			String titulo,
			@RequestParam(value = "nome-autor", required = false)
			String nomeAutor,
			@RequestParam(value = "genero", required = false)
			GeneroLivro genero,
			@RequestParam(value = "ano-publicacao", required = false)
			Integer anoPublicacao,
			@RequestParam(defaultValue = "0")
			Integer pagina,
			@RequestParam(value = "tamanho-pagina", defaultValue = "10")
			Integer tamanhoPagina) {
		Page<Livro> paginaResult = service.pesquisa(isbn, titulo, nomeAutor, genero, anoPublicacao, pagina, tamanhoPagina);
		Page<ResultadoPesquisaLivroDTO> dto = paginaResult.map(mapper::toDto);
		return ResponseEntity.ok(dto);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> atualizar(@PathVariable UUID id, @RequestBody @Valid RegistoLivroDTO dtoLivro) {
		return service.obterLivro(id)
			.map(livro -> {
				Livro livroAux = mapper.toEntity(dtoLivro);
				livro.setIsbn(livroAux.getIsbn());
				livro.setDataPublicacao(livroAux.getDataPublicacao());
				livro.setGenero(livroAux.getGenero());
				livro.setTitulo(livroAux.getTitulo());
				livro.setPreco(livroAux.getPreco());
				livro.setAutor(livroAux.getAutor());
				service.gravar(livro);
				return ResponseEntity.noContent().build();
			})
			.orElse(ResponseEntity.notFound().build());
	}
}
