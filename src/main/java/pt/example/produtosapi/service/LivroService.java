package pt.example.produtosapi.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.repository.LivroRepository;
import pt.example.produtosapi.validator.LivroValidator;

import static pt.example.produtosapi.repository.specs.LivroSpecs.*;

@Service
@RequiredArgsConstructor
public class LivroService {

	private final LivroRepository livroRep;
	private final LivroValidator validator;
	
	public Livro gravar(Livro livro) {
		validator.validar(livro);
		return livroRep.save(livro);
	}
	
	public Optional<Livro> obterLivro(UUID id) {
		return livroRep.findById(id);
	}
	
	public void apagarLivro(Livro livro) {
		livroRep.delete(livro);
	}
	
	public List<Livro> pesquisa(String isbn, String titulo, String nomeAutor, GeneroLivro genero, Integer anoPublicacao) {
//		Specification<Livro> specs = Specification.where(isbnEqual(isbn)).and(tituloLike(titulo)).and(generoEqual(genero));

		Specification<Livro> specs = Specification.where((root, query, cb) -> cb.conjunction()); // 1 = 1
		if (isbn != null)
			specs = specs.and(isbnEqual(isbn));
		
		if (titulo != null)
			specs = specs.and(tituloLike(titulo));
		
		if (genero != null)
			specs = specs.and(generoEqual(genero));
		
		if (anoPublicacao != null)
			specs = specs.and(anoPublicacaoEqual(anoPublicacao));
		
		if (nomeAutor != null)
			specs = specs.and(nomeAutorLike(nomeAutor));
		
		return livroRep.findAll(specs);
	}
	
}
