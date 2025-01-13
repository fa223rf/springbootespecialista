package pt.example.produtosapi.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.repository.LivroRepository;

@Service
@RequiredArgsConstructor
public class LivroService {

	private final LivroRepository livroRep;
	
	public Livro gravar(Livro livro) {
		return livroRep.save(livro);
	}
}
