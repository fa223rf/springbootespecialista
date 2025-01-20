package pt.example.produtosapi.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Client {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Column(name = "client_id", length = 150, nullable = false)
	private String clientId;
	@Column(name = "client_secret", length = 400, nullable = false)
	private String clientSecret;
	@Column(name = "redirect_uri", length = 200, nullable = false)
	private String redirectURI;
	@Column(length = 50)
	private String scope;
}
