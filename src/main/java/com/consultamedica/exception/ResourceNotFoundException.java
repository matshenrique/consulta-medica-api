package com.consultamedica.exception;

/**
 * Exceção lançada quando um recurso não é encontrado (vira HTTP 404).
 * É uma RuntimeException (não precisa de try/catch nem de "throws").
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensagem) {
        super(mensagem);
    }
}
