package pt.example.produtosapi.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.AutorDTO;
import pt.example.produtosapi.controller.mappers.AutorMapper;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.service.AutorService;

@Tag(name = "Autores")
@RestController
@RequestMapping("autores")
@RequiredArgsConstructor
public class AutorController implements GenericController {

	private final AutorService autorSrv;
	private final AutorMapper mapper;

	@PreAuthorize("hasRole('GERENTE')")
	@PostMapping
	@Operation(summary = "Gravar", description = "Criar novo autor")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Autor criado com sucesso"),
		@ApiResponse(responseCode = "422", description = "Erro de validação"),
		@ApiResponse(responseCode = "409", description = "Duplicação: autor já está registado")})
	public ResponseEntity<Void> salvar(@RequestBody @Valid AutorDTO dto) {
		Autor autorEntidade = mapper.toEntity(dto);
		autorSrv.salvar(autorEntidade);

		URI location = this.gerarHeaderLocation(autorEntidade.getId());
		return ResponseEntity.created(location).build();
	}
	
	@PreAuthorize("hasAnyRole('OPERADOR','GERENTE')")
	@GetMapping("{id}")
	@Operation(summary = "Obter detalhes", description = "Retorna dos detalhes do autor pelo Id")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Autor encontrado"),
		@ApiResponse(responseCode = "404", description = "Autor não encontrado.")})
	public ResponseEntity<AutorDTO> obterDetalhes(@PathVariable String id) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		return opt.map(autor -> {
					AutorDTO autorDto = mapper.toDto(autor);
					return ResponseEntity.ok(autorDto);
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PreAuthorize("hasRole('GERENTE')")
	@DeleteMapping("{id}")
	@Operation(summary = "Apagar", description = "Apaga um autor existente")
	@ApiResponses({
		@ApiResponse(responseCode = "204", description = "Autor apagado com sucesso."),
		@ApiResponse(responseCode = "404", description = "Autor não encontrado."),
		@ApiResponse(responseCode = "400", description = "Erro, o autor tem livros")})
	public ResponseEntity<Void> apagar(@PathVariable String id) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		if (opt.isEmpty())
			return ResponseEntity.notFound().build();
		autorSrv.apagar(opt.get());
		return ResponseEntity.noContent().build();
	}

	@GetMapping
	@PreAuthorize("hasAnyRole('OPERADOR','GERENTE')")
	@Operation(summary = "Pesquisa", description = "Efetua pesquisa de autores por paramentros")
	@ApiResponse(responseCode = "200", description = "Pesquisa com sucesso.")
	public ResponseEntity<List<AutorDTO>> filtragem(@RequestParam(value = "nome", required = false) String nome,
			@RequestParam(value = "nacionalidade", required = false) String nacionalidade) {
		
		List<Autor> autores = autorSrv.filtragemByExample(nome, nacionalidade);
		List<AutorDTO> dtoAutores = autores.stream()
				.map(mapper::toDto)
				.collect(Collectors.toList());
		return ResponseEntity.ok(dtoAutores);
	}
	
	@PreAuthorize("hasRole('GERENTE')")
	@PutMapping("{id}")
	@Operation(summary = "Atualizar", description = "Atualiza autor existente")
	@ApiResponses({
		@ApiResponse(responseCode = "204", description = "Autor atualizado com sucesso"),
		@ApiResponse(responseCode = "404", description = "Autor não encontrado"),
		@ApiResponse(responseCode = "422", description = "Erro de validação"),
		@ApiResponse(responseCode = "409", description = "Duplicação: autor já está registado")})
	public ResponseEntity<Void> atualizar(@PathVariable String id, @RequestBody @Valid AutorDTO autor) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		if (opt.isEmpty())
			return ResponseEntity.notFound().build();
		Autor atualizar = opt.get();
		atualizar.setNome(autor.nome());
		atualizar.setDataNascimento(autor.dataNascimento());
		atualizar.setNacionalidade(autor.nacionalidade());
		autorSrv.salvar(atualizar);
		return ResponseEntity.noContent().build();
	}
}
