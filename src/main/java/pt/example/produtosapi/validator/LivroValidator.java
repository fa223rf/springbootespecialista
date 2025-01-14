package pt.example.produtosapi.validator;

import java.util.Optional;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.exceptions.RegistoDuplicadoException;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.repository.LivroRepository;

@Component
@RequiredArgsConstructor
public class LivroValidator {
	private final LivroRepository livroRep;

	public void validar(Livro livro) {
		if (existeIsbn(livro))
			throw new RegistoDuplicadoException("ISBN duplicado!");
	}
	
	private boolean existeIsbn(Livro livro) {
		Optional<Livro> livroEncontrado = livroRep.findByIsbn(livro.getIsbn());
		if (livro.getId() == null)
			return livroEncontrado.isPresent();
		
		return livroEncontrado.map(Livro::getId).stream().anyMatch(id -> ! id.equals(livro.getId()));
	}
}
