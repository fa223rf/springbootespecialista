package pt.example.produtosapi.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import pt.example.produtosapi.model.Cliente;

@Repository
public class Clientes {
	
	private static final String INSERT = "insert into cliente(nome) values(?)";
	private static final String SELECT_ALL = "select * from cliente";
	private static final String UPDATE = "update cliente set nome = ? where id = ?";
	private static final String DELETE = "delete from cliente where id = ?";
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public Cliente salvar(Cliente c) {
		jdbcTemplate.update(INSERT, c.getNome());
		return c;
	}
	
	public List<Cliente> obterTodos() {
		return jdbcTemplate.query(SELECT_ALL, getRowMapper());
	}
	
	public Cliente actualizar(Cliente c) {
		jdbcTemplate.update(UPDATE, c.getNome(), c.getId());
		return c;
	}
	
	public void apagar(Cliente c) {
		jdbcTemplate.update(DELETE, c.getId());
	}
	
	public List<Cliente> pequisaPeloNome(String nome) {
		return jdbcTemplate.query(SELECT_ALL.concat(" where nome like ?"), getRowMapper(), "%"+nome+"%");
	}
	
	private RowMapper<Cliente> getRowMapper() {
		return (rs, rowNum) -> new Cliente(rs.getInt("id"), rs.getString("nome"));
	}
}
