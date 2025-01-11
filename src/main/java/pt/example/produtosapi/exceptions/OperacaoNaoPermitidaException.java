package pt.example.produtosapi.exceptions;

public class OperacaoNaoPermitidaException extends RuntimeException {

	public OperacaoNaoPermitidaException(String message) {
		super(message);
	}

}
