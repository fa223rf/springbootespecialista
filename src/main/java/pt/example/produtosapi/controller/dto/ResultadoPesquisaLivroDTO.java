package pt.example.produtosapi.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import pt.example.produtosapi.model.GeneroLivro;

public record ResultadoPesquisaLivroDTO(
		UUID id,
		String isbn,
		String titulo,
		LocalDate dataPublicacao,
		GeneroLivro genero,
		BigDecimal preco,
		AutorDTO autor
		) {

}
