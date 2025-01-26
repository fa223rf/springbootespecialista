package pt.example.produtosapi.controller.dto;

import java.time.LocalDate;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import pt.example.produtosapi.model.Autor;

@Schema(name = "Autor")
public record AutorDTO(UUID id,
		@NotBlank(message = "Nome é obrigatório")
		@Size(max = 100, min = 2, message = "Nome fora do tamanho permitido")
		String nome,
		
		@NotNull(message = "Data nascimento é obrigatório")
		@Past(message = "Data nascimento deve estar no passado")
		@Schema(name = "Data nascimento")
		LocalDate dataNascimento,
		
		@NotBlank(message = "Nacionalidade é obrigatório")
		@Size(max = 50, min = 2, message = "Nacionalidade fora do tamanho permitido")
		String nacionalidade) {
	
	public Autor mapearParaAutor() {
		Autor a = new Autor();
		a.setNome(nome);
		a.setDataNascimento(dataNascimento);
		a.setNacionalidade(nacionalidade);
		return a;
	}

}
