package pt.example.produtosapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.repository.Clientes;

@Controller
@RequestMapping("/clientes")
public class ClientesController {
	private final Clientes clientes;

	public ClientesController(Clientes clientes) {
		this.clientes = clientes;
	}

	@GetMapping(value = "/{id}")
	@ResponseBody
	public ResponseEntity<Cliente> obterCliente(@PathVariable Integer id) {
		Optional<Cliente> c = clientes.findById(id);
		if (c.isPresent())
			return ResponseEntity.ok(c.get());
		return ResponseEntity.notFound().build();
	}
	
	@PostMapping
	@ResponseBody
	public ResponseEntity<Cliente> gravar(@RequestBody Cliente cliente) {
		Cliente c = clientes.save(cliente);
		return ResponseEntity.ok(c);
	}
	
	@DeleteMapping("/{id}")
	@ResponseBody
	public ResponseEntity<Void> apagar(@PathVariable Integer id) {
		Optional<Cliente> c = clientes.findById(id);
		if (c.isPresent()) {
			clientes.delete(c.get());
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	@ResponseBody
	public ResponseEntity<?> atualizar(@PathVariable Integer id, @RequestBody Cliente cliente) {
		return clientes.findById(id).map(clienteEncontrado -> {
			cliente.setId(clienteEncontrado.getId());
			clientes.save(cliente);
			return ResponseEntity.noContent().build();
		}).orElse(ResponseEntity.notFound().build());
	}
	
	@GetMapping
	@ResponseBody
	public ResponseEntity<List<Cliente>> filtrar(Cliente cliente) {
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreCase().withStringMatcher(StringMatcher.CONTAINING);
		Example<Cliente> example = Example.of(cliente, matcher);
		List<Cliente> resultado = clientes.findAll(example);
		return ResponseEntity.ok(resultado);
	}
}
