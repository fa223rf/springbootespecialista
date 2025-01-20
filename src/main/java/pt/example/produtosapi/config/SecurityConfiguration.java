package pt.example.produtosapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import pt.example.produtosapi.security.CustomUserDetailsService;
import pt.example.produtosapi.security.LoginSocialSuccessHandler;
import pt.example.produtosapi.service.UtilizadorService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class SecurityConfiguration {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, LoginSocialSuccessHandler loginSocial) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults())
				//.formLogin(customizer -> customizer.loginPage("/login").permitAll())
				.authorizeHttpRequests(authorize -> {
					authorize.requestMatchers(HttpMethod.POST, "/utilizadores/**").permitAll();
					authorize.anyRequest().authenticated();
				})
				.oauth2Login(oauth2 -> oauth2.successHandler(loginSocial))
				.build();
	}
	
	@Bean
	public PasswordEncoder passwordEnconder() {
		return new BCryptPasswordEncoder(10);
	}
	
//	@Bean
	public UserDetailsService userDailsService(UtilizadorService service) {
		return new CustomUserDetailsService(service);
	}
	
	@Bean
	public GrantedAuthorityDefaults grantedDefaults() {
		return new GrantedAuthorityDefaults("");
	}
}
