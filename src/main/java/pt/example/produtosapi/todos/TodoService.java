package pt.example.produtosapi.todos;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

	private final TodoRepository repository;
	private final TodoValidator validator;
	
	public TodoService(TodoRepository repository, TodoValidator validator) {
		this.repository = repository;
		this.validator = validator;
	}

	public TodoEntity salvar(TodoEntity e) {
		validator.validar(e);
		return repository.save(e);
	}
}
