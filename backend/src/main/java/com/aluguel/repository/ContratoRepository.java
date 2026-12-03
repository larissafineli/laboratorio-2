package com.aluguel.repository;

import com.aluguel.model.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContratoRepository extends JpaRepository<Contrato, Long> {
    List<Contrato> findAllByOrderByIdDesc();
    List<Contrato> findByPedidoClienteIdOrderByIdDesc(Long clienteId);
    boolean existsByPedidoId(Long pedidoId);
}
