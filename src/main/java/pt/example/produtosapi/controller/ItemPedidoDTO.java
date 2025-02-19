package pt.example.produtosapi.controller;

public class ItemPedidoDTO {
	private Integer quantidade;
	private Integer produto;
	public ItemPedidoDTO(Integer quantidade, Integer produto) {
		this.quantidade = quantidade;
		this.produto = produto;
	}
	public Integer getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
	public Integer getProduto() {
		return produto;
	}
	public void setProduto(Integer produto) {
		this.produto = produto;
	}
	
}
