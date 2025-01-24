package pt.example.produtosapi.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import pt.example.produtosapi.security.CustomAuthentication;

@Controller
public class LoginViewController {
	
	@GetMapping("/login")
	public String paginaLogin() {
		return "login";
	}
	
	@GetMapping("/")
	@ResponseBody
	public String paginaHome(Authentication authentication) {
		if (authentication instanceof CustomAuthentication customAuth)
			System.out.println(customAuth.getName());
		return "olá " + authentication.getName();
	}
	
	@GetMapping("/authorized")
	@ResponseBody
	public String getAuthorizedCode(@RequestParam String code) {
		return "Seu código de autenticação: " + code;
	}
}
