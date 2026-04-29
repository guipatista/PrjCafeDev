package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PedidoRequestDTO {

    @NotNull
    private String descricao;

    @Positive
    private Float valorTotal;

    @NotNull
    private Long clienteId;
    
    
    

	public PedidoRequestDTO(@NotNull String descricao, @Positive @Positive Float valorTotal, @NotNull Long clienteId) {
		super();
		this.descricao = descricao;
		this.valorTotal = valorTotal;
		this.clienteId = clienteId;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Float getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Float valorTotal) {
		this.valorTotal = valorTotal;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
    
    
}
