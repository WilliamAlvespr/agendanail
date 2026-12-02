package com.agendafr.agenda;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, UUID> {
}
