package pt.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Produto;

public interface Produtos extends JpaRepository<Produto, Integer> {

}
