package com.consultamedica.dto;

import com.consultamedica.enums.StatusConsulta;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO de SAÍDA: o que a API devolve ao cliente.
 * Separar da entidade evita expor detalhes internos do banco.
 */
@Getter
@AllArgsConstructor
public class ConsultaResponseDTO {

    private Long id;
    private String nomePaciente;
    private String cpf;
    private String nomeMedico;
    private String especialidade;
    private LocalDate dataConsulta;

    @JsonFormat(pattern = "HH:mm")   // Devolve "14:30" em vez de "14:30:00"
    private LocalTime horarioConsulta;

    private String descricao;
    private StatusConsulta status;
}
