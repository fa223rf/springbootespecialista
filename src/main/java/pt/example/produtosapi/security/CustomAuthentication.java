package pt.example.produtosapi.security;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;

@RequiredArgsConstructor
@Getter
public class CustomAuthentication implements Authentication {

	private final Utilizador userLogged;
	
	@Override
	public String getName() {
		return userLogged.getLogin();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		String[] roles = userLogged.getRoles().split(";");
		return Arrays.stream(roles)
				.map(role -> new SimpleGrantedAuthority("ROLE_" + role))
				.collect(Collectors.toList());
	}

	@Override
	public Object getCredentials() {
		return null;
	}

	@Override
	public Object getDetails() {
		return userLogged;
	}

	@Override
	public Object getPrincipal() {
		return userLogged;
	}

	@Override
	public boolean isAuthenticated() {
		return true;
	}

	@Override
	public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
	}

}
