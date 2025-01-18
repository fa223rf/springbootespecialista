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

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.AutorDTO;
import pt.example.produtosapi.controller.mappers.AutorMapper;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.service.AutorService;

@RestController
@RequestMapping("autores")
@RequiredArgsConstructor
public class AutorController implements GenericController {

	private final AutorService autorSrv;
	private final AutorMapper mapper;
//	private UtilizadorService userLog;

	@PreAuthorize("hasRole('GERENTE')")
	@PostMapping
	public ResponseEntity<Void> salvar(@RequestBody @Valid AutorDTO dto /*, Authentication authentication*/) {
		Autor autorEntidade = mapper.toEntity(dto);
//		UserDetails userLogado = (UserDetails) authentication.getPrincipal();
//		Utilizador utilLogado = userLog.obterPorLogin(userLogado.getUsername());
//		autorEntidade.setIdUser(utilLogado.getId());
//		userLogado.getUsername();
		autorSrv.salvar(autorEntidade);

		// http://localhost:8080/autores/15d7ea9d-36b4-4f99-8b5b-921264f191ce
		URI location = this.gerarHeaderLocation(autorEntidade.getId());
		return ResponseEntity.created(location).build();
	}
	
	@PreAuthorize("hasAnyRole('OPERADOR','GERENTE')")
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
	
	@PreAuthorize("hasRole('GERENTE')")
	@DeleteMapping("{id}")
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
