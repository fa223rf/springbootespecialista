package pt.example.produtosapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import pt.example.produtosapi.repository.Usuario;
import pt.example.produtosapi.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UserDetailsService {

	@Autowired
	private UsuarioRepository usuarioRep;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario u = usuarioRep.findByLogin(username).orElseThrow(() -> new UsernameNotFoundException("Utilizador não exista na base de dados"));
		String[] roles = u.isAdmin() ? new String[] {"ADMIN", "USER"} : new String[] {"USER"};
		return User.withUsername(u.getLogin())
				.password(u.getSenha())
				.roles(roles)
				.build();
	}
	
//	public UserDetails autenticar(Usuario usu) {
//		UserDetails user = loadUserByUsername(usu.getLogin());
//		if ()
//	}

}
