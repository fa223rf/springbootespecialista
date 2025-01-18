package pt.example.produtosapi.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.service.UtilizadorService;

@Component
@RequiredArgsConstructor
public class SecurityService {
	
	private final UtilizadorService service;

	public Utilizador obterUtilizadorLogado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) auth.getPrincipal();
		return service.obterPorLogin(userDetails.getUsername());
	}
}
