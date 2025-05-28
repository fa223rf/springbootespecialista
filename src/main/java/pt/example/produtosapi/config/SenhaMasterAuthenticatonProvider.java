package pt.example.produtosapi.config;

import java.util.List;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

@Component
public class SenhaMasterAuthenticatonProvider implements AuthenticationProvider {

	private final String login = "master";
	private final String senha = "@321";
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		if (login.equals(authentication.getName()) && senha.equals(authentication.getCredentials()))
			return new UsernamePasswordAuthenticationToken("Sou master", null, List.of(new SimpleGrantedAuthority("ADMIN")));
		return null;
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return true;
	}

}
