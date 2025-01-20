package pt.example.produtosapi.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Utilizador {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column(unique = true, length = 20, nullable = false)
	private String login;
	@Column(length = 300, nullable = false)
	private String senha;
//	@Type(ListArrayType.class)
	@Column(name = "roles", length = 100)
	private String roles;
	
	@Column(length = 100, nullable = false)
	private String email;
}
