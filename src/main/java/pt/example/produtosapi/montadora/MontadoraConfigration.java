package pt.example.produtosapi.montadora;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MontadoraConfigration {
	
	@Bean
	public Motor motor() {
		var motor = new Motor();
		motor.setCavalos(120);
		motor.setCilindro(4);
		motor.setLitragem(2.0);
		motor.setModelo("XPTO-1");
		motor.setTipo(TipoMotor.ASPIRADO);
		return motor;
	}
}
