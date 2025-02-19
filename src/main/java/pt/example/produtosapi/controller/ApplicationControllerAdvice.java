package pt.example.produtosapi.controller;

import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import pt.example.produtosapi.exception.RegraNegocioException;

@RestControllerAdvice
public class ApplicationControllerAdvice {

	private static final String ENTITY_NOT_FOUND = "Entidade não encontrada";
	
	@ExceptionHandler(RegraNegocioException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String tratarRegraNegocioException(RegraNegocioException e) {
		return e.getMessage();
	}
	
	@ExceptionHandler
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleEntityNotFoundException(EntityNotFoundException e) {
		return ENTITY_NOT_FOUND;
	}

	@ExceptionHandler
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public List<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		return e.getAllErrors().stream().map(ObjectError::getDefaultMessage).collect(Collectors.toList());
	}
}
