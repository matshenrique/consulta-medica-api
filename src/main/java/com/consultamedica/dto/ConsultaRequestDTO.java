package com.consultamedica.dto;

import com.consultamedica.enums.StatusConsulta;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO de ENTRADA: define exatamente o que o cliente pode enviar no JSON.
 * Note que NÃO existe "id": ele é gerado pelo banco, o cliente não escolhe.
 */
@Getter
@Setter
public class ConsultaRequestDTO {

    @NotBlank(message = "O nome do paciente é obrigatório")
    private String nomePaciente;

    @NotBlank(message = "O CPF é obrigatório")
    @Pattern(regexp = "^(\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})$",
            message = "CPF inválido. Use 11 dígitos ou o formato 000.000.000-00")
    private String cpf;

    @NotBlank(message = "O nome do médico é obrigatório")
    private String nomeMedico;

    @NotBlank(message = "A especialidade é obrigatória")
    private String especialidade;

    @NotNull(message = "A data da consulta é obrigatória")
    @FutureOrPresent(message = "A data da consulta não pode ser anterior à data atual")
    private LocalDate dataConsulta;

    @NotNull(message = "O horário da consulta é obrigatório")
    private LocalTime horarioConsulta;

    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
    private String descricao;

    // Opcional: se vier nulo no cadastro, o Service define AGENDADA.
    // Valores fora do enum geram HTTP 400 automaticamente.
    private StatusConsulta status;
}
