package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.PedidoRequestDTO;
import com.example.demo.dto.PedidoResponseDTO;
import com.example.demo.entity.Cliente;
import com.example.demo.entity.Pedido;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidosRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidosRepository, ClienteRepository clienteRepository) {
        this.pedidosRepository = pedidosRepository;
        this.clienteRepository = clienteRepository;
    }

    public PedidoResponseDTO salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException(
                        "Não é possível salvar o pedido: Cliente ID " + dto.getClienteId() + " não encontrado."));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal().floatValue());
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setCliente(cliente);

        Pedido salvo = pedidosRepository.save(pedido);

        return new PedidoResponseDTO(
                salvo.getId(),
                salvo.getDescricao(),
                salvo.getValorTotal(),
                salvo.getDataPedido(),
                salvo.getCliente().getNome()
        );
    }

    public PedidoResponseDTO buscarPorId(Long id) {

        Pedido pedido = pedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getDescricao(),
                pedido.getValorTotal(),
                pedido.getDataPedido(),
                pedido.getCliente().getNome()
        );
    }

    public List<PedidoResponseDTO> listar() {

        return pedidosRepository.findAll()
                .stream()
                .map(pedido -> new PedidoResponseDTO(
                        pedido.getId(),
                        pedido.getDescricao(),
                        pedido.getValorTotal(),
                        pedido.getDataPedido(),
                        pedido.getCliente().getNome()
                ))
                .toList();
    }

    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) {

        Pedido pedido = pedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal().floatValue());
        pedido.setCliente(cliente);

        Pedido atualizado = pedidosRepository.save(pedido);

        return new PedidoResponseDTO(
                atualizado.getId(),
                atualizado.getDescricao(),
                atualizado.getValorTotal(),
                atualizado.getDataPedido(),
                atualizado.getCliente().getNome()
        );
    }

    public void deletar(Long id) {

        Pedido pedido = pedidosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedidosRepository.delete(pedido);
    }
}