package pt.example.produtosapi.config;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import pt.example.produtosapi.controller.UsuarioService;
import pt.example.produtosapi.model.IdentificacaoUser;
import pt.example.produtosapi.model.Usuario;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
	private final UsuarioService userSrv;
	private final PasswordEncoder passEnc;
	
	public CustomAuthenticationProvider(UsuarioService userSrv, PasswordEncoder passEnc) {
		this.userSrv = userSrv;
		this.passEnc = passEnc;
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String login = authentication.getName();
		String senha = (String) authentication.getCredentials();
		Usuario user = userSrv.obterUsuarioComPermissoes(login);
		if (user != null && passEnc.matches(senha, user.getSenha())) {
			return new CustomAuthentication(
					new IdentificacaoUser(user.getId(), user.getLogin(), user.getNome(), user.getPermissoes()));
		}
		return null;
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
	}

}
