package com.aluguel.dto;

import com.aluguel.model.Papel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @NotBlank @Size(min = 3) String login,
        @NotBlank @Size(min = 6, message = "senha com no minimo 6 caracteres") String senha,
        @NotNull Papel papel,
        @NotBlank String nome,
        @Valid DadosCliente cliente) {}
