package pt.example.produtosapi.montadora;

public class HondaHRV extends Carro {

	public HondaHRV(Motor motor) {
		super(motor);
		setModelo("HRV");
		setCor("preto");
		setMontadora(Montadora.HONDA);
	}

}
