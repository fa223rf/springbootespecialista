package pt.example.produtosapi.jwt;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import pt.example.produtosapi.ProdutosApiApplication;
import pt.example.produtosapi.repository.Usuario;

@Service
public class JwtService {
	
	@Value("${security.jwt.expiracao}")
	private Long expiracao;
	@Value("${security.jwt.chave-assinatura}")
	private String chaveAssinatura;
	
	public String gerarToken(Usuario user) {
		LocalDateTime dataHoraExpiracao = LocalDateTime.now().plusMinutes(expiracao);
		Date data = Date.from(dataHoraExpiracao.atZone(ZoneId.systemDefault()).toInstant());
		return Jwts.builder()
				.subject(user.getLogin())
				.expiration(data)
				.signWith(getSecretKey())
				.compact();
	}
	
	private SecretKey getSecretKey() {
		return Keys.hmacShaKeyFor(chaveAssinatura.getBytes(StandardCharsets.UTF_8));
	}
	
	private Claims obterClaims(String token) {
		return Jwts.parser().verifyWith(getSecretKey())
			.build().parseSignedClaims(token).getPayload();
	}
	
	public boolean tokenValido(String token) {
		try {
			Claims claims = obterClaims(token);
			Date expircacao = claims.getExpiration();
			LocalDateTime datetime = expircacao.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
			return LocalDateTime.now().isBefore(datetime);
		} catch (ExpiredJwtException e) {
			return false;
		}
	}
	
	public String obterLogin(String token) {
		return obterClaims(token).getSubject();
	}
	
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ProdutosApiApplication.class);
		JwtService serv = context.getBean(JwtService.class);
		Usuario u = new Usuario();
		u.setLogin("Fulano");
		String token = serv.gerarToken(u);
		System.out.println(token);
		System.out.println("Token válido? " + serv.tokenValido(token) );
		System.out.println("User: " + serv.obterLogin(token));
	}
}
