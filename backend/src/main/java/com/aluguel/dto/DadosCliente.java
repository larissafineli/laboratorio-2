package com.aluguel.dto;

import com.aluguel.model.Rendimento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

public record DadosCliente(
        @NotBlank String rg,
        @NotBlank @Pattern(regexp = "\\d{11}", message = "CPF deve ter 11 digitos") String cpf,
        @NotBlank String nome,
        @NotBlank String endereco,
        String profissao,
        @Size(max = 3, message = "maximo de 3 rendimentos") @Valid List<Rendimento> rendimentos) {}
