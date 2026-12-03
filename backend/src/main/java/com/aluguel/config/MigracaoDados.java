package com.aluguel.config;

import com.aluguel.model.Contrato;
import com.aluguel.model.StatusPedido;
import com.aluguel.repository.AgenteRepository;
import com.aluguel.repository.ContratoRepository;
import com.aluguel.repository.PedidoRepository;
import com.aluguel.repository.UsuarioRepository;
import com.aluguel.service.UsuarioService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Completa dados gravados antes das entidades Agente e Contrato existirem:
 * cria o Agente de cada usuario agente e o Contrato de cada pedido ja CONTRATADO.
 */
@Component
public class MigracaoDados implements ApplicationRunner {

    private final UsuarioRepository usuarios;
    private final AgenteRepository agentes;
    private final PedidoRepository pedidos;
    private final ContratoRepository contratos;
    private final UsuarioService usuarioService;

    public MigracaoDados(UsuarioRepository usuarios, AgenteRepository agentes, PedidoRepository pedidos,
                         ContratoRepository contratos, UsuarioService usuarioService) {
        this.usuarios = usuarios;
        this.agentes = agentes;
        this.pedidos = pedidos;
        this.contratos = contratos;
        this.usuarioService = usuarioService;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        usuarios.findAll().stream()
                .filter(u -> u.getPapel().isAgente() && !agentes.existsById(u.getId()))
                .forEach(usuarioService::criarAgente);

        pedidos.findByStatus(StatusPedido.CONTRATADO).stream()
                .filter(p -> !contratos.existsByPedidoId(p.getId()))
                .forEach(p -> {
                    Contrato c = new Contrato();
                    c.setPedido(p);
                    c.setValorTotal(Contrato.calcularValorTotal(p));
                    c.setTipoPropriedade(p.getAutomovel().getProprietario());
                    contratos.save(c);
                });
    }
}
