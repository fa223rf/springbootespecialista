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

import pt.example.produtosapi.model.Produto;
import pt.example.produtosapi.repository.Produtos;

@RestController
@RequestMapping("produtos")
public class ProdutosController {
	private final Produtos produtos;

	public ProdutosController(Produtos produtos) {
		this.produtos = produtos;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Produto gravar(@RequestBody @Valid Produto produto) {
		return produtos.save(produto);
	}

	@PutMapping("{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizar(@PathVariable Integer id, @RequestBody @Valid Produto produto) {
		Produto pEncon = produtos.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
		produto.setId(pEncon.getId());
		produtos.save(produto);
	}
	
	@GetMapping("{id}")
	public Produto obterProduto(@PathVariable Integer id) {
		return produtos.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
	}
	
	@DeleteMapping("{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void apagar(@PathVariable Integer id) {
		Produto e = produtos.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
		produtos.delete(e);
	}
	
	@GetMapping
	public List<Produto> filtrar(Produto cliente) {
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreCase().withStringMatcher(StringMatcher.CONTAINING);
		Example<Produto> example = Example.of(cliente, matcher);
		return produtos.findAll(example);
	}
}
