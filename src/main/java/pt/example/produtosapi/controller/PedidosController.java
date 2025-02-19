package pt.example.produtosapi.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import pt.example.produtosapi.model.Pedido;
import pt.example.produtosapi.model.StatusPedido;
import pt.example.produtosapi.service.PedidoServiceImpl;

@RestController
@RequestMapping("pedidos")
public class PedidosController {

	private final PedidoServiceImpl servicePedidos;

	public PedidosController(PedidoServiceImpl servicePedidos) {
		this.servicePedidos = servicePedidos;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Integer gravar(@RequestBody @Valid PedidoDTO pedidoDto) {
		Pedido p = servicePedidos.save(pedidoDto);
		return p.getId();
	}
	
	@PatchMapping("{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizarEstado(@PathVariable Integer id, @RequestBody String novoEstado) {
		servicePedidos.atualizaEstado(id, StatusPedido.valueOf(novoEstado));
	}
}
