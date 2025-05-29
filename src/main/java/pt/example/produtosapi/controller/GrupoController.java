package pt.example.produtosapi.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.model.Grupo;
import pt.example.produtosapi.repository.GrupoRepository;

@RestController
@RequestMapping("/grupos")
public class GrupoController {

	private final GrupoRepository grupoRep;
	
	public GrupoController(GrupoRepository grupoRep) {
		this.grupoRep = grupoRep;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	@Transactional
	public ResponseEntity<Grupo> gravar(@RequestBody Grupo grupo) {
		grupoRep.save(grupo);
		return ResponseEntity.ok(grupo);
	}
	
	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<Grupo>> listar() {
		return ResponseEntity.ok(grupoRep.findAll());
	}
}
