package pt.example.produtosapi.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UtilizadorDTO(
		@NotBlank(message = "Login obrigatório")
		String login,
		@NotBlank(message = "Email obrigatório")
		@Email(message = "Formato inválido")
		String email,
		@NotBlank(message = "Password obrigatório")
		String senha,
		String roles) {

}
