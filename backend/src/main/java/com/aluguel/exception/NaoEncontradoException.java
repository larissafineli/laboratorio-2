package com.aluguel.exception;

public class NaoEncontradoException extends RuntimeException {
    public NaoEncontradoException(String msg) {
        super(msg);
    }
}
