package pt.example.produtosapi.service;

import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Client;
import pt.example.produtosapi.repository.ClientRepository;

@Service
@RequiredArgsConstructor
public class ClientService {

	private final ClientRepository clieRep;
	private final PasswordEncoder encoder;
	
	public Client gravar(Client c) {
		var p = encoder.encode(c.getClientSecret());
		c.setClientSecret(p);
		return clieRep.save(c);
	}
	
	public Client obterPorClientId(String clientId) {
		return clieRep.findByClientId(clientId);
	}
	
	public Client findById(UUID id) {
		return clieRep.findById(id).orElse(null);
	}
}
