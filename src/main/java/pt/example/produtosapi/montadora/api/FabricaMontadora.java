package pt.example.produtosapi.montadora.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.montadora.CarroStatus;
import pt.example.produtosapi.montadora.Chave;
import pt.example.produtosapi.montadora.HondaHRV;
import pt.example.produtosapi.montadora.Motor;

@RestController
@RequestMapping("carros")
public class FabricaMontadora {

	@Autowired
	@Qualifier("motorTurbo")
	private Motor motor;

	@PostMapping
	public CarroStatus ligarCarro(@RequestBody Chave chave) {
		var carro = new HondaHRV(motor);
		return carro.darIgnicao(chave);
	}
}
