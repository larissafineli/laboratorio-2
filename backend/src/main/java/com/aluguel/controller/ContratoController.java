package com.aluguel.controller;

import com.aluguel.model.Contrato;
import com.aluguel.service.ContratoService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/** Consulta dos contratos de aluguel (a execucao fica em POST /api/pedidos/{id}/contratar). */
@RestController
@RequestMapping("/api/contratos")
public class ContratoController {

    private final ContratoService service;

    public ContratoController(ContratoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Contrato> listar(Authentication auth) {
        return service.listar(auth.getName());
    }
}
