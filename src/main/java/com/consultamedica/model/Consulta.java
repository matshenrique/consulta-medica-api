package com.consultamedica.model;

import com.consultamedica.enums.StatusConsulta;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidade JPA: cada objeto Consulta vira uma linha na tabela "consultas".
 */
@Entity
@Table(name = "tb_consultas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomePaciente;

    @Column(nullable = false, length = 14)
    private String cpf;

    @Column(nullable = false)
    private String nomeMedico;

    @Column(nullable = false)
    private String especialidade;

    @Column(nullable = false)
    private LocalDate dataConsulta;

    @Column(nullable = false)
    private LocalTime horarioConsulta;

    @Column(length = 500)
    private String descricao;

    // STRING grava o nome ("AGENDADA") em vez da posição (0, 1, 2),
    // o que evita bugs se a ordem do enum mudar um dia.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusConsulta status;
}
