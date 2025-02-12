package pt.example.produtosapi.repository;

import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Cliente;
import pt.example.produtosapi.model.Pedido;

public interface Pedidos extends JpaRepository<Pedido, Integer> {
	Set<Pedido> findByCliente(Cliente c);
}
