package pt.example.produtosapi.controller;

public final class TokenDto {

	private final String login;
	private final String token;

	public TokenDto(String login, String token) {
		this.login = login;
		this.token = token;
	}

	public String getLogin() {
		return login;
	}

	public String getToken() {
		return token;
	}
	
		
}
