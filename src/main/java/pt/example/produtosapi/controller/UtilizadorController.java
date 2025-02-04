package pt.example.produtosapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.controller.dto.UtilizadorDTO;
import pt.example.produtosapi.controller.mappers.UtilizadorMapper;
import pt.example.produtosapi.service.UtilizadorService;

@RestController
@RequestMapping("utilizadores")
@RequiredArgsConstructor
//@CrossOrigin("*")
public class UtilizadorController {
	private final UtilizadorService service;
	private final UtilizadorMapper mapper;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public void salvar(@RequestBody @Valid UtilizadorDTO dto) {
		var user = mapper.toEntity(dto);
		service.salvar(user);
	}
}
