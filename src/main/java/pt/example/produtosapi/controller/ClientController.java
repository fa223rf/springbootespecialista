package pt.example.produtosapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Client;
import pt.example.produtosapi.service.ClientService;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

	private final ClientService service;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@PreAuthorize("hasRole('GERENTE')")
	public void criarClient(@RequestBody Client cliente) {
		service.gravar(cliente);
	}
}
