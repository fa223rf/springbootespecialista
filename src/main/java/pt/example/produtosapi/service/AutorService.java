package pt.example.produtosapi.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.exceptions.OperacaoNaoPermitidaException;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.repository.AutorRepository;
import pt.example.produtosapi.repository.LivroRepository;
import pt.example.produtosapi.validator.AutorValidator;

@Service
@RequiredArgsConstructor
public class AutorService {

	private final AutorRepository autorRep;
	private final AutorValidator autorVal;
	private final LivroRepository livroRep;

	public void salvar(Autor a) {
		autorVal.validar(a);
		autorRep.save(a);
	}
	
	public Optional<Autor> obterDetalhes(UUID id) {
		return autorRep.findById(id);
	}
	
	public void apagar(Autor a) {
		if (possuiLivro(a))
			throw new OperacaoNaoPermitidaException("Não é permitido apagar o autor com livros!");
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
	
	private boolean possuiLivro(Autor a) {
		return livroRep.existsByAutor(a);
	}
}
