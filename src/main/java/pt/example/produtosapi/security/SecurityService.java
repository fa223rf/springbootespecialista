package pt.example.produtosapi.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import pt.example.produtosapi.model.Utilizador;

public final class SecurityService {

	public static Utilizador obterUtilizadorLogado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth instanceof CustomAuthentication customAth)
			return (Utilizador) customAth.getPrincipal();
		return null;
	}
}
