package pt.example.produtosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pt.example.produtosapi.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
	List<Produto> findByNome(String nomee);
}
