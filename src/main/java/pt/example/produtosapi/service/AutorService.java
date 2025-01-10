package pt.example.produtosapi.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.repository.AutorRepository;

@Service
public class AutorService {

	private final AutorRepository autorRep;

	public AutorService(AutorRepository autorRep) {
		this.autorRep = autorRep;
	}
	
	public void salvar(Autor a) {
		autorRep.save(a);
	}
	
	public Optional<Autor> obterDetalhes(UUID id) {
		return autorRep.findById(id);
	}
	
	public void apagar(Autor a) {
		autorRep.delete(a);
	}
	
	public List<Autor> filtragem(String nome, String nacionalidade) {
		if (nome != null && nacionalidade != null)
			return autorRep.findByNomeAndNacionalidade(nome, nacionalidade);
		if (nome != null)
			return autorRep.findByNome(nome);
		if (nacionalidade != null)
			return autorRep.findByNacionalidade(nacionalidade);
		return autorRep.findAll();
	}
}
