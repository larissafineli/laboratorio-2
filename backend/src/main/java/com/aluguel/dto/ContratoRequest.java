package com.aluguel.dto;

import com.aluguel.model.TipoProprietario;
import jakarta.validation.constraints.NotNull;

/** Dados para executar o contrato: em nome de quem o automovel fica registrado. */
public record ContratoRequest(@NotNull TipoProprietario tipoPropriedade) {}
