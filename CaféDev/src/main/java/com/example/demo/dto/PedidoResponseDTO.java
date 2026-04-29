package com.example.demo.dto;

import java.time.LocalDateTime;

public class PedidoResponseDTO {
	  private Long id;
	    private String descricao;
	    private Double valorTotal;
	    private LocalDateTime dataPedido;
	    private String nomeCliente;
		public Long getId() {
			return id;
		}
		
		
		public PedidoResponseDTO() {}
		
		public PedidoResponseDTO(Long id, String descricao, Double valorTotal, LocalDateTime dataPedido, String nomeCliente) {
			this.id = id;
			this.descricao = descricao;
			this.valorTotal = valorTotal;
			this.dataPedido = dataPedido;
			this.nomeCliente = nomeCliente;
		}




		public void setId(Long id) {
			this.id = id;
		}
		public String getDescricao() {
			return descricao;
		}
		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}
		public Double getValorTotal() {
			return valorTotal;
		}
		public void setValorTotal(Double valorTotal) {
			this.valorTotal = valorTotal;
		}
		public LocalDateTime getDataPedido() {
			return dataPedido;
		}
		public void setDataPedido(LocalDateTime dataPedido) {
			this.dataPedido = dataPedido;
		}
		public String getNomeCliente() {
			return nomeCliente;
		}
		public void setNomeCliente(String nomeCliente) {
			this.nomeCliente = nomeCliente;
		}
	    
}
