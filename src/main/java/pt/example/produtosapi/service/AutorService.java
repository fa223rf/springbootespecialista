package pt.example.produtosapi.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.exceptions.OperacaoNaoPermitidaException;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.repository.AutorRepository;
import pt.example.produtosapi.repository.LivroRepository;
import pt.example.produtosapi.security.SecurityService;
import pt.example.produtosapi.validator.AutorValidator;

@Service
@RequiredArgsConstructor
public class AutorService {

	private final AutorRepository autorRep;
	private final AutorValidator autorVal;
	private final LivroRepository livroRep;
	private final SecurityService securSrv;

	public void salvar(Autor a) {
		autorVal.validar(a);
		if (a.getId() == null) {
			Utilizador logado = securSrv.obterUtilizadorLogado();
			a.setUserLog(logado);
		}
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
	
	public List<Autor> filtragemByExample(String nome, String nacionalidade) {
		var autor = new Autor();
		autor.setNome(nome);
		autor.setNacionalidade(nacionalidade);
		
		ExampleMatcher matcher = ExampleMatcher.matching()
				.withIgnoreNullValues()
				.withIgnorePaths("id", "dataCriacao")
				.withIgnoreCase()
				.withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

		Example<Autor> example = Example.of(autor, matcher);
		return autorRep.findAll(example);
	}
	
	
	private boolean possuiLivro(Autor a) {
		return livroRep.existsByAutor(a);
	}
}
