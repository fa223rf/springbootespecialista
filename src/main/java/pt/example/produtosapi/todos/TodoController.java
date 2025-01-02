package pt.example.produtosapi.todos;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("todos")
public class TodoController {
	private final TodoService service;
	
	public TodoController(TodoService service) {
		this.service = service;
	}

	@PostMapping
	public TodoEntity salvar(@RequestBody TodoEntity e) {
		try {
			return service.salvar(e);
		} catch (IllegalArgumentException ex) {
			var m = ex.getMessage();
			throw new ResponseStatusException(HttpStatus.CONFLICT, m);
		}
	}
}
