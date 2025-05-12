package pt.example.produtosapi.jwt;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import pt.example.produtosapi.service.UsuarioServiceImpl;

public class JwtAuthFilter extends OncePerRequestFilter {

	private final JwtService jwtSrv;
	private final UsuarioServiceImpl usuarioSrv;
	
	public JwtAuthFilter(JwtService jwtSrv, UsuarioServiceImpl usuarioSrv) {
		this.jwtSrv = jwtSrv;
		this.usuarioSrv = usuarioSrv;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String authorization = request.getHeader("Authorization");
		if (authorization != null && authorization.startsWith("Bearer")) {
			String token = authorization.split(" ")[1];
			if (jwtSrv.tokenValido(token)) {
				String login = jwtSrv.obterLogin(token);
				UserDetails usuario = usuarioSrv.loadUserByUsername(login);
				UsernamePasswordAuthenticationToken user = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
				user.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(user);
			}
		}

		filterChain.doFilter(request, response);
	}

}
