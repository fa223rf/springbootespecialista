package pt.example.produtosapi.todos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component
public class TodoValidator {

	private final TodoRepository repository;
	
	@Value("${app.todos.descricao}")
	private String lerPropriedade;

	public TodoValidator(TodoRepository repository) {
		this.repository = repository;
	}
	
	public void validar(TodoEntity todo) {
		if (existeTodoComDescricao(todo.getDescricao()))
			throw new IllegalArgumentException("Já existe Todo com esta descricao!");
		
	}

	private boolean existeTodoComDescricao(String descricao) {
		return repository.existsByDescricao(descricao);
	}
	
	public void imprimirDescricao() {
		System.out.println(lerPropriedade);
	}
}
