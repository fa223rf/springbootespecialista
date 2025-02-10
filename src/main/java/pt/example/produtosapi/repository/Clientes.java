package pt.example.produtosapi.repository;

import java.util.List;

import javax.persistence.EntityManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.model.Cliente;

@Repository
public class Clientes {
	
	@Autowired
	private EntityManager entityManager;
	
	@Transactional
	public Cliente salvar(Cliente c) {
		entityManager.persist(c);
		return c;
	}
	
	@Transactional(readOnly = true)
	public List<Cliente> obterTodos() {
		return entityManager.createQuery("from Cliente", Cliente.class).getResultList();
	}

	@Transactional
	public Cliente actualizar(Cliente c) {
		return entityManager.merge(c);
	}
	
	@Transactional
	public void apagar(Cliente c) {
		if (! entityManager.contains(c))
			c = entityManager.merge(c);
		entityManager.remove(c);
	}
	
	@Transactional
	public void apagar(Integer id) {
		Cliente c = entityManager.find(Cliente.class, id);
		apagar(c);
	}

	@Transactional(readOnly = true)
	public List<Cliente> pequisaPeloNome(String nome) {
		String jpql = "select c from Cliente c where nome like :nome";
		return entityManager.createQuery(jpql, Cliente.class).setParameter("nome", "%"+nome+"%").getResultList();
	}

}
