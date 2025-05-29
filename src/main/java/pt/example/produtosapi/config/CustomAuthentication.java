package pt.example.produtosapi.config;

import java.util.Collection;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import pt.example.produtosapi.model.IdentificacaoUser;

public class CustomAuthentication implements Authentication {

	private final IdentificacaoUser idenUser;
	
	public CustomAuthentication(IdentificacaoUser idenUser) {
		if (idenUser == null)
			throw new ExceptionInInitializerError("Nao é possivel criar uma autenticação sem a identificacao do user.");
		this.idenUser = idenUser;
	}

	@Override
	public String getName() {
		return idenUser.getNome();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return idenUser.getPermissoes().stream().map(perm -> new SimpleGrantedAuthority(perm)).toList();
	}

	@Override
	public Object getCredentials() {
		return null;
	}

	@Override
	public Object getDetails() {
		return null;
	}

	@Override
	public Object getPrincipal() {
		return this.idenUser;
	}

	@Override
	public boolean isAuthenticated() {
		return true;
	}

	@Override
	public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
		throw new IllegalArgumentException("não precisa de chamar porque está autenticado");
	}

}
