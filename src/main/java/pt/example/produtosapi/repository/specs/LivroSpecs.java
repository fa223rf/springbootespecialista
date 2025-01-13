package pt.example.produtosapi.repository.specs;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;

public final class LivroSpecs {

	public static Specification<Livro> isbnEqual(String isbn) {
		return (root, query, cb) -> cb.equal(root.get("isbn"), isbn);
	}
	
	public static Specification<Livro> tituloLike(String titulo) { // where upper(titulo) like '%:titulo%'
		return (root, query, cb) -> cb.like(cb.upper(root.get("titulo")), "%" + titulo.toUpperCase() + "%");
	}
	
	public static Specification<Livro> generoEqual(GeneroLivro genero) {
		return (root, query, cb) -> cb.equal(root.get("genero"), genero);
	}
	
	public static Specification<Livro> anoPublicacaoEqual(Integer dataPublicacao) {
		//where year(dataPublicacao) = :dataPublicacao
		//verificar se funcao year existe na BD
		return (root, query, cb) -> cb.equal(cb.function("YEAR", Integer.class, root.get("dataPublicacao")), dataPublicacao);
	}
	
	public static Specification<Livro> nomeAutorLike(String nomeAutor) {
		return (root, query, cb) -> cb.like(cb.lower(root.get("autor").get("nome")), "%" + nomeAutor.toLowerCase() + "%");
	}
	
	public static Specification<Livro> nomeAutorLikeV2(String nomeAutor) {
		return (root, query, cb) -> {
			Join<?, ?> joinAutor = root.join("autor", JoinType.INNER);
			return cb.like(cb.lower(joinAutor.get("nome")), "%" + nomeAutor.toLowerCase() + "%");
		};
	}
}
