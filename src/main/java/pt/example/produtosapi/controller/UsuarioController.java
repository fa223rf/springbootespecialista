package pt.example.produtosapi.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import pt.example.produtosapi.jwt.JwtService;
import pt.example.produtosapi.repository.Usuario;
import pt.example.produtosapi.repository.UsuarioRepository;
import pt.example.produtosapi.service.UsuarioServiceImpl;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioRepository userrep;
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	private UsuarioServiceImpl usarServ;
	@Autowired
	private JwtService jwtService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Usuario gravar(@RequestBody @Valid Usuario user) {
		user.setSenha(encoder.encode(user.getSenha()));
		return userrep.save(user);
	}
	
	@PostMapping("/auth")
	@ResponseStatus(HttpStatus.OK)
	public TokenDto autenticar(@RequestBody CredenciaisDto credenciais) {
		try {
			UserDetails userDet = usarServ.loadUserByUsername(credenciais.getLogin());
			if (encoder.matches(credenciais.getSenha(), userDet.getPassword())) {
				Usuario auten = new Usuario();
				auten.setLogin(credenciais.getLogin());
				return new TokenDto(userDet.getUsername(), jwtService.gerarToken(auten));
			}
			else
				throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "senha inválida");
		} catch (UsernameNotFoundException e) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
		}
	}
}
