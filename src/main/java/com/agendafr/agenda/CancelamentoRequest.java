package com.agendafr.agenda;

import java.util.UUID;

public record CancelamentoRequest(UUID id, String motivo, String solicitante) {
    
}
