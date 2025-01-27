package pt.example.produtosapi.common;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;
import pt.example.produtosapi.controller.dto.ErroCampo;
import pt.example.produtosapi.controller.dto.ErroResposta;
import pt.example.produtosapi.exceptions.CampoInvalidoException;
import pt.example.produtosapi.exceptions.OperacaoNaoPermitidaException;
import pt.example.produtosapi.exceptions.RegistoDuplicadoException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
	public ErroResposta handleMethodArgumentNotValidation(MethodArgumentNotValidException e) {
		log.error("Erro de validação: {}", e.getMessage());
		List<ErroCampo> listaErros = e.getFieldErrors().stream()
				.map(fe -> new ErroCampo(fe.getField(), fe.getDefaultMessage()))
				.collect(Collectors.toList());
		return new ErroResposta(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação!", listaErros);
	}

	@ExceptionHandler(RegistoDuplicadoException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ErroResposta handleRegistoDuplicadoException(RegistoDuplicadoException e) {
		return ErroResposta.conflito(e.getMessage());
	}
	
	@ExceptionHandler
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErroResposta handleOperacaoNaoPermitidaException(OperacaoNaoPermitidaException e) {
		return ErroResposta.respostaPadrao(e.getMessage());
	}

	@ExceptionHandler
	@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
	public ErroResposta handleCampoInvalidoException(CampoInvalidoException e) {
		return new ErroResposta(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação",
				List.of(new ErroCampo(e.getCampo(), e.getMessage())));
	}
	
	@ExceptionHandler
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public ErroResposta handleAccessDenied(AccessDeniedException e) {
		return new ErroResposta(HttpStatus.FORBIDDEN.value(), "Acesso negado.");
	}
	
	@ExceptionHandler	
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ErroResposta hangleErrosNaoTratados(RuntimeException e) {
		System.out.println(e.getMessage());
		log.error("Ocorreu erro inesperado.", e);
		return new ErroResposta(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Ocorreu um erro inesperado!");
	}
}
