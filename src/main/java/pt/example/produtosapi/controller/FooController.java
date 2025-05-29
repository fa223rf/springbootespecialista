package pt.example.produtosapi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FooController {

	@GetMapping("/public")
	public ResponseEntity<String> publico() {
		return ResponseEntity.ok("publico");
	}

	@GetMapping("/private")
	public ResponseEntity<String> privado(Authentication auth) {
		return ResponseEntity.ok("privado, user: " + auth.getName());
	}

	@GetMapping("/admin")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> pagAdmin() {
		return ResponseEntity.ok("página admin");
	}
}
