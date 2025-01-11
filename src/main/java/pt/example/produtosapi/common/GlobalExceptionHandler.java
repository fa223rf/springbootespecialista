package pt.example.produtosapi.common;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pt.example.produtosapi.controller.dto.ErroCampo;
import pt.example.produtosapi.controller.dto.ErroResposta;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
	public ErroResposta handleMethodArgumentNotValidation(MethodArgumentNotValidException e) {
		List<ErroCampo> listaErros = e.getFieldErrors().stream()
				.map(fe -> new ErroCampo(fe.getField(), fe.getDefaultMessage()))
				.collect(Collectors.toList());
		return new ErroResposta(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação!", listaErros);
	}
}
