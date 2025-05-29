package pt.example.produtosapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.model.Usuario;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	private final UsuarioService userSrv;

	public UsuarioController(UsuarioService userSrv) {
		this.userSrv = userSrv;
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Usuario> gravar(@RequestBody RegistoUserDTO dto) {
		Usuario gravado = userSrv.gravar(dto.getUsuario(), dto.getPermissoes());
		return ResponseEntity.ok(gravado);
	}
}
