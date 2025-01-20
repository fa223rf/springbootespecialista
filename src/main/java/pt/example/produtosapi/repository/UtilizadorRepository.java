package pt.example.produtosapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Utilizador;

public interface UtilizadorRepository extends JpaRepository<Utilizador, UUID> {
	Utilizador findByLogin(String login);
	Utilizador findByEmail(String email);
}
