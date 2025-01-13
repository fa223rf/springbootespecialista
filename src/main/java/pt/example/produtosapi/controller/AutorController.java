package pt.example.produtosapi.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import pt.example.produtosapi.controller.dto.AutorDTO;
import pt.example.produtosapi.controller.dto.ErroResposta;
import pt.example.produtosapi.controller.mappers.AutorMapper;
import pt.example.produtosapi.exceptions.OperacaoNaoPermitidaException;
import pt.example.produtosapi.exceptions.RegistoDuplicadoException;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.service.AutorService;

@RestController
@RequestMapping("autores")
public class AutorController {

	private final AutorService autorSrv;
	private final AutorMapper mapper;
	
	public AutorController(AutorService autorSrv, AutorMapper mapper) {
		this.autorSrv = autorSrv;
		this.mapper = mapper;
	}

	@PostMapping
	public ResponseEntity<?> salvar(@RequestBody @Valid AutorDTO dto) {
		Autor autorEntidade = mapper.toEntity(dto);
		try {
			autorSrv.salvar(autorEntidade);
		} catch (RegistoDuplicadoException e) {
			var erroDto = ErroResposta.conflito(e.getMessage());
			return ResponseEntity.status(erroDto.status()).body(erroDto);
		}

		// http://localhost:8080/autores/15d7ea9d-36b4-4f99-8b5b-921264f191ce
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
				.buildAndExpand(autorEntidade.getId()).toUri();
		
		return ResponseEntity.created(location).build();
	}
	
	@GetMapping("{id}")
	public ResponseEntity<AutorDTO> obterDetalhes(@PathVariable String id) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		return opt.map(autor -> {
					AutorDTO autorDto = mapper.toDto(autor);
					return ResponseEntity.ok(autorDto);
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> apagar(@PathVariable String id) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		if (opt.isEmpty())
			return ResponseEntity.notFound().build();
		try {
			autorSrv.apagar(opt.get());
			return ResponseEntity.noContent().build();
		} catch (OperacaoNaoPermitidaException e) {
			var erroDto = ErroResposta.respostaPadrao(e.getMessage());
			return ResponseEntity.status(erroDto.status()).body(erroDto);
		}
	}
	
	@GetMapping
	public ResponseEntity<List<AutorDTO>> filtragem(@RequestParam(value = "nome", required = false) String nome,
			@RequestParam(value = "nacionalidade", required = false) String nacionalidade) {
		
		List<Autor> autores = autorSrv.filtragemByExample(nome, nacionalidade);
		List<AutorDTO> dtoAutores = autores.stream()
				.map(mapper::toDto)
				.collect(Collectors.toList());
		return ResponseEntity.ok(dtoAutores);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Object> atualizar(@PathVariable String id, @RequestBody @Valid AutorDTO autor) {
		UUID uuid = UUID.fromString(id);
		Optional<Autor> opt = autorSrv.obterDetalhes(uuid);
		if (opt.isEmpty())
			return ResponseEntity.notFound().build();
		Autor atualizar = opt.get();
		atualizar.setNome(autor.nome());
		atualizar.setDataNascimento(autor.dataNascimento());
		atualizar.setNacionalidade(autor.nacionalidade());
		try {
			autorSrv.salvar(atualizar);
			return ResponseEntity.noContent().build();
		} catch (RegistoDuplicadoException e) {
			var erroDto = ErroResposta.conflito(e.getMessage());
			return ResponseEntity.status(erroDto.status()).body(erroDto);
		}
	}
}
