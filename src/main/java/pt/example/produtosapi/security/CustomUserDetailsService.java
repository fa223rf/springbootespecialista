package pt.example.produtosapi.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import lombok.RequiredArgsConstructor;
import pt.example.produtosapi.model.Utilizador;
import pt.example.produtosapi.service.UtilizadorService;

@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final UtilizadorService service;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Utilizador util = service.obterPorLogin(username);
		if (util == null) {
			System.out.println("user nao existe");
			throw new UsernameNotFoundException("Utilizador não encontrado.");
		}
		return User.builder()
				.username(util.getLogin())
				.password(util.getSenha())
				.roles(util.getRoles())
				.build();
	}

}
