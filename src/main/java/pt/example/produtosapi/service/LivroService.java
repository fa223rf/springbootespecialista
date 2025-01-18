package pt.example.produtosapi.service;

import static pt.example.produtosapi.repository.specs.LivroSpecs.anoPublicacaoEqual;
import static pt.example.produtosapi.repository.specs.LivroSpecs.generoEqual;
import static pt.example.produtosapi.repository.specs.LivroSpecs.isbnEqual;
import static pt.example.produtosapi.repository.specs.LivroSpecs.nomeAutorLike;
import static pt.example.produtosapi.repository.specs.LivroSpecs.tituloLike;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.repository.LivroRepository;
import pt.example.produtosapi.security.SecurityService;
import pt.example.produtosapi.validator.LivroValidator;

@Service
@RequiredArgsConstructor
public class LivroService {

	private final LivroRepository livroRep;
	private final LivroValidator validator;
	private final SecurityService loggedSer;
	
	public Livro gravar(Livro livro) {
		validator.validar(livro);
		if (livro.getId() == null) {
			Utilizador u = loggedSer.obterUtilizadorLogado();
			livro.setIdUser(u);
		}
			
		return livroRep.save(livro);
	}
	
	public Optional<Livro> obterLivro(UUID id) {
		return livroRep.findById(id);
	}
	
	public void apagarLivro(Livro livro) {
		livroRep.delete(livro);
	}
	
	public Page<Livro> pesquisa(String isbn, String titulo, String nomeAutor, GeneroLivro genero, Integer anoPublicacao,
			Integer pagina, Integer tamanhoPagina) {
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
		
		Pageable pageRequest = PageRequest.of(pagina, tamanhoPagina);
		
		return livroRep.findAll(specs, pageRequest);
	}
	
}
