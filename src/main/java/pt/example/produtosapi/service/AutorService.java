package pt.example.produtosapi.service;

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
}
