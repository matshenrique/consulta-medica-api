package com.consultamedica.service;

import com.consultamedica.dto.ConsultaRequestDTO;
import com.consultamedica.dto.ConsultaResponseDTO;
import com.consultamedica.enums.StatusConsulta;
import com.consultamedica.exception.ResourceNotFoundException;
import com.consultamedica.model.Consulta;
import com.consultamedica.repository.ConsultaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Camada de regras de negócio.
 * O Controller só recebe/devolve HTTP; quem decide e valida é o Service.
 */
@Service
@RequiredArgsConstructor   // Lombok: cria o construtor com os campos final (injeção de dependência)
public class ConsultaService {

    private final ConsultaRepository repository;

    @Transactional
    public ConsultaResponseDTO criar(ConsultaRequestDTO dto) {
        validarDataEHorario(dto);

        Consulta consulta = new Consulta();
        copiarDados(dto, consulta);
        // Se o cliente não informar o status, toda consulta nova começa como AGENDADA
        consulta.setStatus(dto.getStatus() != null ? dto.getStatus() : StatusConsulta.AGENDADA);

        return toResponse(repository.save(consulta));   // INSERT
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponseDTO> listar() {
        return repository.findAll()                     // SELECT * FROM consultas
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ConsultaResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    @Transactional
    public ConsultaResponseDTO atualizar(Long id, ConsultaRequestDTO dto) {
        Consulta consulta = buscarEntidade(id);         // 404 se não existir
        validarDataEHorario(dto);

        copiarDados(dto, consulta);
        // Na atualização, se o status não vier, mantém o que já existia
        if (dto.getStatus() != null) {
            consulta.setStatus(dto.getStatus());
        }

        return toResponse(repository.save(consulta));   // UPDATE (o id já existe)
    }

    @Transactional
    public void excluir(Long id) {
        Consulta consulta = buscarEntidade(id);         // 404 se não existir
        repository.delete(consulta);                    // DELETE
    }

    // ---------- métodos auxiliares ----------

    private Consulta buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada com id " + id));
    }

    // Regra extra: se a consulta é hoje, o horário não pode já ter passado
    // (a data no passado já é barrada pelo @FutureOrPresent do DTO)
    private void validarDataEHorario(ConsultaRequestDTO dto) {
        if (dto.getDataConsulta().equals(LocalDate.now())
                && dto.getHorarioConsulta().isBefore(LocalTime.now())) {
            throw new IllegalArgumentException("O horário da consulta não pode ser anterior ao horário atual");
        }
    }

    private void copiarDados(ConsultaRequestDTO dto, Consulta consulta) {
        consulta.setNomePaciente(dto.getNomePaciente().trim());
        consulta.setCpf(dto.getCpf());
        consulta.setNomeMedico(dto.getNomeMedico().trim());
        consulta.setEspecialidade(dto.getEspecialidade().trim());
        consulta.setDataConsulta(dto.getDataConsulta());
        consulta.setHorarioConsulta(dto.getHorarioConsulta());
        consulta.setDescricao(dto.getDescricao());
    }

    // Entidade -> DTO de saída
    private ConsultaResponseDTO toResponse(Consulta c) {
        return new ConsultaResponseDTO(
                c.getId(),
                c.getNomePaciente(),
                c.getCpf(),
                c.getNomeMedico(),
                c.getEspecialidade(),
                c.getDataConsulta(),
                c.getHorarioConsulta(),
                c.getDescricao(),
                c.getStatus());
    }
}
