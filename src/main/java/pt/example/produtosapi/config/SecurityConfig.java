package pt.example.produtosapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http,
			SenhaMasterAuthenticatonProvider masterAuth,
			CustomAuthenticationProvider customAuth,
			CustomFilter filter) throws Exception {
		return http
		.csrf(AbstractHttpConfigurer::disable)
		.authorizeHttpRequests(customizer -> {
			customizer.requestMatchers("/public").permitAll();
			customizer.anyRequest().authenticated();
		})
		.httpBasic(Customizer.withDefaults())
		.formLogin(Customizer.withDefaults())
		.authenticationProvider(masterAuth)
		.authenticationProvider(customAuth)
		.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
		.build();
	}
	
	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails user = User.builder().username("xico").password(passwordEncoder().encode("123")).authorities("USER").build();
		UserDetails admin = User.builder().username("admin").password(passwordEncoder().encode("321")).authorities("USER", "ADMIN").build();
		return new InMemoryUserDetailsManager(user, admin);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(10);
	}
	
	@Bean
	public GrantedAuthorityDefaults defaultGrantedAuthority() {
		return new GrantedAuthorityDefaults("");
	}
}
