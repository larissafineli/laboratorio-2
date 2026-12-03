package com.aluguel.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Contrato de aluguel, gerado pela execucao de um pedido aprovado. */
@Entity
@Table(name = "contratos")
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "pedido_id", unique = true)
    private Pedido pedido;

    /** Agente que executou o contrato (nulo apenas em contratos anteriores a esta entidade). */
    @ManyToOne
    @JoinColumn(name = "agente_id")
    private Agente agente;

    /** Nula apenas em contratos anteriores a esta entidade. */
    private LocalDate dataAssinatura;

    @Column(nullable = false)
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoProprietario tipoPropriedade;

    /** Diaria x numero de diarias (no minimo uma). */
    public static BigDecimal calcularValorTotal(Pedido p) {
        long dias = Math.max(1, ChronoUnit.DAYS.between(p.getDataInicio(), p.getDataFim()));
        return p.getValorDiaria().multiply(BigDecimal.valueOf(dias));
    }

    public Long getId() { return id; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public Agente getAgente() { return agente; }
    public void setAgente(Agente agente) { this.agente = agente; }
    public LocalDate getDataAssinatura() { return dataAssinatura; }
    public void setDataAssinatura(LocalDate d) { this.dataAssinatura = d; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal v) { this.valorTotal = v; }
    public TipoProprietario getTipoPropriedade() { return tipoPropriedade; }
    public void setTipoPropriedade(TipoProprietario t) { this.tipoPropriedade = t; }
}
