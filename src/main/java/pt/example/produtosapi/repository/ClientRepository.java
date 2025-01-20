package pt.example.produtosapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Client;

public interface ClientRepository extends JpaRepository<Client, UUID> {
	Client findByClientId(String clientId);
}
