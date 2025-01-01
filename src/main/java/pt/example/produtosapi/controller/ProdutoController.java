package pt.example.produtosapi.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.model.Produto;
import pt.example.produtosapi.repository.ProdutoRepository;

@RestController
@RequestMapping("produtos")
public class ProdutoController {
	
	private final ProdutoRepository produtoRep;

	public ProdutoController(ProdutoRepository produtoRep) {
		this.produtoRep = produtoRep;
	}

	@PostMapping
	public Produto salvar(@RequestBody Produto p) {
		var id = UUID.randomUUID().toString();
		p.setId(id);
		produtoRep.save(p);
		return p;
	}

	@GetMapping("{id}")
	public Produto obterPorId(@PathVariable("id") String id) {
		return produtoRep.findById(id).orElse(null);
	}
	
	@DeleteMapping("{id}")
	public void deletar(@PathVariable("id") String id) {
		produtoRep.deleteById(id);
	}
	
	@PutMapping("{id}")
	public void actualizar(@PathVariable("id") String id, @RequestBody Produto p) {
		p.setId(id);
		produtoRep.save(p);
	}
	
	@GetMapping
	public List<Produto> buscar(@RequestParam("nome") String nome) {
		return produtoRep.findByNome(nome);
	}
}
