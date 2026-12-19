package com.consultamedica.enums;

/**
 * Situações possíveis de uma consulta.
 * Como é um enum, qualquer outro valor enviado no JSON é rejeitado (HTTP 400).
 */
public enum StatusConsulta {
    AGENDADA,
    REALIZADA,
    CANCELADA
}
