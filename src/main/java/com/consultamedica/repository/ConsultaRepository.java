package com.consultamedica.repository;

import com.consultamedica.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Camada de acesso a dados.
 *
 * Ao estender JpaRepository<Consulta, Long> (entidade, tipo do id) ganhamos prontos:
 * save(), findAll(), findById(), existsById(), deleteById()... sem escrever SQL.
 * O Spring cria a implementação em tempo de execução.
 */
@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
}
