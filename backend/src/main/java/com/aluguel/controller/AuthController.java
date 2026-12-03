package com.aluguel.controller;

import com.aluguel.dto.RegistroRequest;
import com.aluguel.dto.UsuarioResponse;
import com.aluguel.dto.LoginRequest;
import com.aluguel.dto.LoginResponse;
import com.aluguel.service.TokenService;
import com.aluguel.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UsuarioService service;

    private final AuthenticationManager authManager;
    private final TokenService tokens;

    public AuthController(UsuarioService service, AuthenticationManager authManager, TokenService tokens) {
        this.service = service;
        this.authManager = authManager;
        this.tokens = tokens;
    }

    /** Cadastro previo (publico). */
    @PostMapping("/auth/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse registrar(@Valid @RequestBody RegistroRequest req) {
        return service.registrar(req);
    }

    /** Login com usuario e senha: devolve o JWT usado nas demais requisicoes. */
    @PostMapping("/auth/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        authManager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(req.login(), req.senha()));
        UsuarioResponse usuario = service.resposta(req.login());
        return new LoginResponse(tokens.gerar(usuario.login(), usuario.papel()), usuario);
    }

    @GetMapping("/auth/me")
    public UsuarioResponse me(Authentication auth) {
        return service.resposta(auth.getName());
    }

    @GetMapping("/bancos")
    public List<UsuarioResponse> bancos() {
        return service.bancos();
    }
}
