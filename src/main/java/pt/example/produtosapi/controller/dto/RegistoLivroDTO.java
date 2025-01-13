package pt.example.produtosapi.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import org.hibernate.validator.constraints.ISBN;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import pt.example.produtosapi.model.GeneroLivro;

public record RegistoLivroDTO(
		@NotBlank(message = "Isbn é obrigatório")
		@ISBN(message = "ISBN com formato inválido")
		String isbn,
		@NotBlank(message = "Titulo é obrigatório")
		String titulo,
		@NotNull(message = "Data de publicacao é obrigatório")
		@Past(message = "Data de publicacao nao pode ser futura")
		LocalDate dataPublicacao,
		GeneroLivro genero,
		BigDecimal preco,
		@NotNull(message = "Autor é obrigatório")
		UUID idAutor
		) {
}
