package pt.example.produtosapi.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.service.UtilizadorService;

@Component
@RequiredArgsConstructor
public class LoginSocialSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

	private final UtilizadorService service;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws ServletException, IOException {
		OAuth2AuthenticationToken oauth2AuthTok = (OAuth2AuthenticationToken) authentication;
		OAuth2User oauth2User = oauth2AuthTok.getPrincipal();
		String email = oauth2User.getAttribute("email");
		Utilizador user = service.obterPorEmail(email);
		if (user == null) { // caso o email nao esteja registado na bd
			user = criarUtilizadorPorDefeito(email);
		}
		authentication = new CustomAuthentication(user);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		super.onAuthenticationSuccess(request, response, authentication);
	}
	
	private Utilizador criarUtilizadorPorDefeito(String email) {
		Utilizador u = new Utilizador();
		u.setEmail(email);
		u.setLogin(email.substring(0, email.indexOf('@')));
		u.setRoles("OPERADOR");
		u.setSenha("321");
		service.salvar(u);
		return u;
	}

}
