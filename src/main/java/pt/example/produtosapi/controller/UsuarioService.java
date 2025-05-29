package pt.example.produtosapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.model.Grupo;
import pt.example.produtosapi.model.Usuario;
import pt.example.produtosapi.model.UsuarioGrupo;
import pt.example.produtosapi.repository.GrupoRepository;
import pt.example.produtosapi.repository.UsuarioGrupoRepository;
import pt.example.produtosapi.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository userRep;
	private final GrupoRepository grupoRep;
	private final UsuarioGrupoRepository userGrpRep;
	private final PasswordEncoder passwordEncoder;

	public UsuarioService(UsuarioRepository userRep, GrupoRepository grupoRep, UsuarioGrupoRepository userGrpRep,
			PasswordEncoder passwordEncoder) {
		this.userRep = userRep;
		this.grupoRep = grupoRep;
		this.userGrpRep = userGrpRep;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Transactional
	public Usuario gravar(Usuario usuario, List<String> permissoes) {
		usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
		userRep.save(usuario);
		List<UsuarioGrupo> usersGrupo = permissoes.stream().map(nomeGrupo -> {
			Optional<Grupo> possGr = grupoRep.findByNome(nomeGrupo);
			if (possGr.isPresent()) {
				return new UsuarioGrupo(usuario, possGr.get());
			}
			return null;
		}).filter(ug -> ug != null).toList();
		userGrpRep.saveAll(usersGrupo);
		return usuario;
	}
	
	public Usuario obterUsuarioComPermissoes(String login) {
		Usuario user = userRep.findByLogin(login).orElse(null);
		if (user != null) {
			user.setPermissoes(userGrpRep.findPermissoesByUsuario(user));
		}
		return user;
	}
}
