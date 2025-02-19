package pt.example.produtosapi.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.controller.ItemPedidoDTO;
import pt.example.produtosapi.controller.PedidoDTO;
import pt.example.produtosapi.exception.RegraNegocioException;
import pt.example.produtosapi.model.ItemPedido;
import pt.example.produtosapi.model.Pedido;
import pt.example.produtosapi.model.StatusPedido;
import pt.example.produtosapi.repository.Clientes;
import pt.example.produtosapi.repository.ItensPedido;
import pt.example.produtosapi.repository.Pedidos;
import pt.example.produtosapi.repository.Produtos;

@Service
public class PedidoServiceImpl {
	private final Pedidos pedidosRep;
	private final Clientes clientesRep;
	private final Produtos produtosRep;
	private final ItensPedido itemsRep;
	
	public PedidoServiceImpl(Pedidos pedidosRep, Clientes clientesRep, Produtos produtosRep, ItensPedido itemsRep) {
		this.pedidosRep = pedidosRep;
		this.clientesRep = clientesRep;
		this.produtosRep = produtosRep;
		this.itemsRep = itemsRep;
	}

	@Transactional
	public Pedido save(PedidoDTO pDto) {
		Pedido pedido = new Pedido();
		pedido.setTotal(pDto.getTotal());
		pedido.setDataPedido(LocalDate.now());
		pedido.setStatus(StatusPedido.REALIZADO);
		pedido.setCliente(clientesRep.findById(pDto.getCliente())
				.orElseThrow(() -> new RegraNegocioException("Código cliente inválido.")));
		List<ItemPedido> items = converterItems(pedido, pDto.getItems());
		pedidosRep.save(pedido);
		itemsRep.saveAll(items);
		pedido.setItens(items);
		return pedido;
	}
	
	@Transactional
	public void atualizaEstado(Integer id, StatusPedido estado) {
		Pedido encontrado = pedidosRep.findById(id).orElseThrow(EntityNotFoundException::new);
		encontrado.setStatus(estado);
		pedidosRep.save(encontrado);
	}
	
	private List<ItemPedido> converterItems(Pedido pedido, List<ItemPedidoDTO> itemDto) {
		if (itemDto.isEmpty())
			throw new RegraNegocioException("Não é possivel realizar pedido sem items.");
		return itemDto.stream()
		.map(dto -> {
			ItemPedido item = new ItemPedido();
			item.setQuantidade(dto.getQuantidade());
			item.setPedido(pedido);
			item.setProduto(produtosRep.findById(dto.getProduto())
					.orElseThrow(()-> new RegraNegocioException("Código produto inválido: " + dto.getProduto())));
			return item;
		})
		.collect(Collectors.toList());
	}
}
