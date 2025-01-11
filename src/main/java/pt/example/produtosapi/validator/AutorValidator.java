package pt.example.produtosapi.validator;

import java.util.Optional;

import org.springframework.stereotype.Component;

import pt.example.produtosapi.exceptions.RegistoDuplicadoException;
import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.repository.AutorRepository;

@Component
public class AutorValidator {

	private final AutorRepository autorRep;

	public AutorValidator(AutorRepository autorRep) {
		this.autorRep = autorRep;
	}

	public void validar(Autor autor) {
		if (existeAutorRegistado(autor))
			throw new RegistoDuplicadoException("Autor já existe!");
	}
	
	private boolean existeAutorRegistado(Autor autor) {
		Optional<Autor> autorEncontrado = autorRep.findByNomeAndDataNascimentoAndNacionalidade(autor.getNome(),
				autor.getDataNascimento(), autor.getNacionalidade());

		if (autor.getId() == null)
			return autorEncontrado.isPresent();
		
		return autorEncontrado.isPresent() && ! autor.getId().equals(autorEncontrado.get().getId());
	}
}
