package com.aluguel.service;

import com.aluguel.exception.RegraNegocioException;
import com.aluguel.exception.NaoEncontradoException;
import com.aluguel.exception.AcessoNegadoException;
import com.aluguel.dto.ContratoRequest;
import com.aluguel.model.*;
import com.aluguel.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class ContratoService {

    private final ContratoRepository contratos;
    private final PedidoRepository pedidos;
    private final ClienteRepository clientes;
    private final AgenteRepository agentes;
    private final UsuarioService usuarioService;

    public ContratoService(ContratoRepository contratos, PedidoRepository pedidos, ClienteRepository clientes,
                           AgenteRepository agentes, UsuarioService usuarioService) {
        this.contratos = contratos;
        this.pedidos = pedidos;
        this.clientes = clientes;
        this.agentes = agentes;
        this.usuarioService = usuarioService;
    }

    /** Agentes veem todos os contratos; o cliente ve apenas os proprios. */
    @Transactional(readOnly = true)
    public List<Contrato> listar(String login) {
        Usuario u = usuarioService.porLogin(login);
        if (u.getPapel().isAgente()) return contratos.findAllByOrderByIdDesc();
        return clientes.findByUsuarioId(u.getId())
                .map(c -> contratos.findByPedidoClienteIdOrderByIdDesc(c.getId()))
                .orElse(List.of());
    }

    @Transactional
    public Contrato executar(Long pedidoId, ContratoRequest req, String login) {
        Usuario u = usuarioService.porLogin(login);
        if (!u.getPapel().isAgente()) throw new AcessoNegadoException("Apenas agentes");
        Agente agente = agentes.findById(u.getId())
                .orElseThrow(() -> new NaoEncontradoException("Agente nao encontrado"));
        Pedido p = pedidos.findById(pedidoId)
                .orElseThrow(() -> new NaoEncontradoException("Pedido nao encontrado"));
        if (p.getStatus() != StatusPedido.APROVADO) {
            throw new RegraNegocioException("Apenas pedidos aprovados podem virar contrato");
        }
        p.setStatus(StatusPedido.CONTRATADO);
        p.getAutomovel().setProprietario(req.tipoPropriedade());

        Contrato c = new Contrato();
        c.setPedido(p);
        c.setAgente(agente);
        c.setDataAssinatura(LocalDate.now());
        c.setValorTotal(Contrato.calcularValorTotal(p));
        c.setTipoPropriedade(req.tipoPropriedade());
        return contratos.save(c);
    }
}
