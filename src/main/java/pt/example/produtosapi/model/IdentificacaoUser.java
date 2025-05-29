package pt.example.produtosapi.model;

import java.util.List;

public class IdentificacaoUser {

	private String id;
	private String login;
	private String nome;
	private List<String> permissoes;

	public IdentificacaoUser(String id, String login, String nome, List<String> permissoes) {
		this.id = id;
		this.login = login;
		this.nome = nome;
		this.permissoes = permissoes;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<String> getPermissoes() {
		return permissoes;
	}

	public void setPermissoes(List<String> permissoes) {
		this.permissoes = permissoes;
	}
	
	
}
