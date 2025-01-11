package pt.example.produtosapi.controller.dto;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import pt.example.produtosapi.model.Autor;

public record AutorDTO(UUID id,
		@NotBlank(message = "Nome é obrigatório") String nome,
		@NotNull(message = "Data nascimento é obrigatório") LocalDate dataNascimento,
		@NotBlank(message = "Nacionalidade é obrigatório") String nacionalidade) {
	
	public Autor mapearParaAutor() {
		Autor a = new Autor();
		a.setNome(nome);
		a.setDataNascimento(dataNascimento);
		a.setNacionalidade(nacionalidade);
		return a;
	}

}
