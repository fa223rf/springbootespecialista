package pt.example.produtosapi.controller.dto;

import java.util.List;

import org.springframework.http.HttpStatus;

public record ErroResposta(int status, String mensagem, List<ErroCampo> erros) {

	public ErroResposta(int status, String mensagem) {
		this(status, mensagem, List.of());
	}

	public static ErroResposta respostaPadrao(String mensagem) {
		return new ErroResposta(HttpStatus.BAD_REQUEST.value(), mensagem);
	}
	
	public static ErroResposta conflito(String mensagem) {
		return new ErroResposta(HttpStatus.CONFLICT.value(), mensagem);
	}
}
