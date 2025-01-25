package pt.example.produtosapi.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.service.UtilizadorService;

@Component
@RequiredArgsConstructor
public class JwtCustomAuthenticationFilter extends OncePerRequestFilter {

	private final UtilizadorService userSrv;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		
		if (deveConverter(auth)) {
			String login = auth.getName();
			Utilizador u = userSrv.obterPorLogin(login);
			auth = new CustomAuthentication(u);
			SecurityContextHolder.getContext().setAuthentication(auth);
		}
			
		filterChain.doFilter(request, response);
	}

	private boolean deveConverter(Authentication auth) {
		return auth != null && auth instanceof JwtAuthenticationToken;
	}

}
