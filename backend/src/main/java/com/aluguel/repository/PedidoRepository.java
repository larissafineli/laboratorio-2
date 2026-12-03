package com.aluguel.repository;

import com.aluguel.model.Pedido;
import com.aluguel.model.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteIdOrderByIdDesc(Long clienteId);
    List<Pedido> findAllByOrderByIdDesc();
    List<Pedido> findByStatus(StatusPedido status);
    boolean existsByClienteId(Long clienteId);
    boolean existsByAutomovelId(Long automovelId);
}
