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
		Utilizador u = service.obterPorEmail(email);
		authentication = new CustomAuthentication(u);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		super.onAuthenticationSuccess(request, response, authentication);
	}

}
