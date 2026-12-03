package com.aluguel.dto;

import com.aluguel.model.Papel;

public record UsuarioResponse(Long id, String login, String nome, Papel papel, Long clienteId) {}
