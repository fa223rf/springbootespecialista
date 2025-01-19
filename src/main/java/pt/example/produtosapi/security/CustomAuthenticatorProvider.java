package pt.example.produtosapi.security;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.service.UtilizadorService;

@Component
@RequiredArgsConstructor
public class CustomAuthenticatorProvider implements AuthenticationProvider {

	private final UtilizadorService userSer;
	private final PasswordEncoder encoder;
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String login = authentication.getName();
		String senhaDigitada = authentication.getCredentials().toString();
		Utilizador userEncontrado = userSer.obterPorLogin(login);
		if (userEncontrado != null) {
			boolean isPasswordOk = encoder.matches(senhaDigitada, userEncontrado.getSenha());
			if (isPasswordOk)
				return new CustomAuthentication(userEncontrado);			
		}
		throw new UsernameNotFoundException("Login e/ou password incorretos.");
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
	}

}
