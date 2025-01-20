package pt.example.produtosapi.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.repository.UtilizadorRepository;

@Service
@RequiredArgsConstructor
public class UtilizadorService {

	private final UtilizadorRepository utilizRep;
	private final PasswordEncoder enconder;
	
	public void salvar(Utilizador user) {
		user.setSenha(enconder.encode(user.getSenha()));
		utilizRep.save(user);
	}
	
	public Utilizador obterPorLogin(String login) {
		return utilizRep.findByLogin(login);
	}
	
	public Utilizador obterPorEmail(String email) {
		return utilizRep.findByEmail(email);
	}
}
