package pt.example.produtosapi.controller;

import java.util.List;

import pt.example.produtosapi.model.Usuario;

public class RegistoUserDTO {

	private Usuario usuario;
	private List<String> permissoes;
	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public List<String> getPermissoes() {
		return permissoes;
	}
	public void setPermissoes(List<String> permissoes) {
		this.permissoes = permissoes;
	}
	
	
}
