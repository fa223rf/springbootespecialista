package pt.example.produtosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pt.example.produtosapi.model.Cliente;

public interface Clientes extends JpaRepository<Cliente, Integer> {
	List<Cliente> findByNomeLike(String nome);

	@Query("select c from Cliente c where c.nome like :nome")
	List<Cliente> encontrarPeloNome(@Param("nome") String nome);
	
	boolean existsByNome(String nome);
	
	@Query("select c from Cliente c left join c.pedidos where c.id = :id")
	Cliente findByIdFetchPedidos(@Param("id") Integer id);
}
