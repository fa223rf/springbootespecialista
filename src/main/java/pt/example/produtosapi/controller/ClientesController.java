package pt.example.produtosapi.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.repository.Clientes;

@RestController
@RequestMapping("/clientes")
@Api("Api clientes")
public class ClientesController {
	private final Clientes clientes;

	public ClientesController(Clientes clientes) {
		this.clientes = clientes;
	}

	@GetMapping("{id}") //por defeito http 200 se sucesso
	@ApiOperation("Obter detalhes de um cliente")
	@ApiResponses({
		@ApiResponse(code = 200, message = "Cliente encontrado"),
		@ApiResponse(code = 400, message = "Cliente não encontrado")
	})
	public Cliente obterCliente(@PathVariable @ApiParam("id do cliente") Integer id) {
		return clientes.findById(id) 
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Cliente gravar(@RequestBody @Valid Cliente cliente) {
		return clientes.save(cliente);
	}
	
	@DeleteMapping("{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void apagar(@PathVariable Integer id) {
		Cliente e = clientes.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
		clientes.delete(e);
	}
	
	@PutMapping("{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizar(@PathVariable Integer id, @RequestBody @Valid Cliente cliente) {
		Cliente clienteEncontrado = clientes.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
		cliente.setId(clienteEncontrado.getId());
		clientes.save(cliente);
	}
	
	@GetMapping
	public List<Cliente> filtrar(Cliente cliente) {
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreCase().withStringMatcher(StringMatcher.CONTAINING);
		Example<Cliente> example = Example.of(cliente, matcher);
		return clientes.findAll(example);
	}
}
