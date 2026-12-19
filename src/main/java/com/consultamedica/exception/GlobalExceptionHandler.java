package com.consultamedica.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tratamento CENTRALIZADO de erros.
 * Qualquer exceção lançada em Controller/Service chega aqui e vira uma resposta JSON padronizada.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 - recurso não encontrado
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex) {
        return montarErro(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    // 400 - falha no Bean Validation (@Valid): devolve a lista de campos com erro
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(erro -> campos.put(erro.getField(), erro.getDefaultMessage()));
        return montarErro(HttpStatus.BAD_REQUEST, "Dados inválidos na requisição", campos);
    }

    // 400 - JSON malformado, status fora do enum, data/horário em formato errado
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleJsonInvalido(HttpMessageNotReadableException ex) {
        String mensagem = "Corpo da requisição inválido. Verifique o JSON e os formatos: "
                + "status (AGENDADA, REALIZADA ou CANCELADA), dataConsulta (yyyy-MM-dd) e horarioConsulta (HH:mm)";
        return montarErro(HttpStatus.BAD_REQUEST, mensagem, null);
    }

    // 400 - id da URL não numérico (ex.: /consultas/abc)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> handleTipoInvalido(MethodArgumentTypeMismatchException ex) {
        return montarErro(HttpStatus.BAD_REQUEST, "Valor inválido para o parâmetro '" + ex.getName() + "'", null);
    }

    // 400 - regra de negócio violada no Service
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleRegraDeNegocio(IllegalArgumentException ex) {
        return montarErro(HttpStatus.BAD_REQUEST, ex.getMessage(), null);
    }

    // 500 - qualquer erro inesperado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleErroInterno(Exception ex) {

        if (ex instanceof ErrorResponse erroSpring) {
            HttpStatus status = HttpStatus.valueOf(erroSpring.getStatusCode().value());
            return montarErro(status, status.getReasonPhrase(), null);
        }
        return montarErro(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno no servidor", null);
    }

    // Monta o corpo padrão da resposta de erro
    private ResponseEntity<Map<String, Object>> montarErro(HttpStatus status, String mensagem, Map<String, String> campos) {
        Map<String, Object> corpo = new LinkedHashMap<>();
        corpo.put("timestamp", LocalDateTime.now());
        corpo.put("status", status.value());
        corpo.put("erro", status.getReasonPhrase());
        corpo.put("mensagem", mensagem);
        if (campos != null) {
            corpo.put("campos", campos);
        }
        return ResponseEntity.status(status).body(corpo);
    }
}
