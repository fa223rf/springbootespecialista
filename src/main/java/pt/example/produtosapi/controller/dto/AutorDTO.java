package pt.example.produtosapi.controller.dto;

import java.time.LocalDate;
import java.util.UUID;

import pt.example.produtosapi.model.Autor;

public record AutorDTO(UUID id, String nome, LocalDate dataNascimento, String nacionalidade) {
	
	public Autor mapearParaAutor() {
		Autor a = new Autor();
		a.setNome(nome);
		a.setDataNascimento(dataNascimento);
		a.setNacionalidade(nacionalidade);
		return a;
	}

}
