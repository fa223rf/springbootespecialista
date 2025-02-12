package pt.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.ItemPedido;

public interface ItensPedido extends JpaRepository<ItemPedido, Integer> {

}
