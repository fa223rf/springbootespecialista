package pt.example.produtosapi.montadora;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MontadoraConfigration {
	
	@Bean("aspirado")
	public Motor motorAspirado() {
		var motor = new Motor();
		motor.setCavalos(120);
		motor.setCilindro(4);
		motor.setLitragem(2.0);
		motor.setModelo("XPTO-1");
		motor.setTipo(TipoMotor.ASPIRADO);
		return motor;
	}
	
	@Bean
	@Primary
	public Motor motorEletrico() {
		var motor = new Motor();
		motor.setCavalos(90);
		motor.setCilindro(1);
		motor.setLitragem(2.0);
		motor.setModelo("EL-34");
		motor.setTipo(TipoMotor.ELETRICO);
		return motor;
	}
	
	@Bean
	public Motor motorTurbo() {
		var motor = new Motor();
		motor.setCavalos(180);
		motor.setCilindro(4);
		motor.setLitragem(4.0);
		motor.setModelo("TU-10");
		motor.setTipo(TipoMotor.TURBO);
		return motor;
	}
}
