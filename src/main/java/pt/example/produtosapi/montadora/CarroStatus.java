package pt.example.produtosapi.montadora;

public record CarroStatus(String mensagem) {
	public CarroStatus {
		if (mensagem == null)
			throw new IllegalArgumentException("Mensagem tem ser preenchida");
	}
}
