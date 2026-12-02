package com.agendafr.agenda;

import java.util.UUID;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "agendamentos")
public class Agendamento {
    @Id
    private UUID id;

    private LocalDateTime inicio;
    private int duracaoMinutos;
    @Enumerated(EnumType.STRING)
    private ModeloUnha modelo;
    @ManyToOne(cascade = CascadeType.PERSIST, optional = false)
    private Cliente cliente;

    protected Agendamento(LocalDateTime inicio, ModeloUnha modelo, Cliente cliente) {
        if (inicio == null || cliente == null || modelo == null) {
            throw new IllegalArgumentException("Horário de início, modelo e cliente são obrigatórios.");
        }

        this.inicio = inicio;
        this.duracaoMinutos = modelo.getDuracaoMinutos();
        this.modelo = modelo;
        this.cliente = cliente;
        this.id = UUID.randomUUID();
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return inicio.plusMinutes(duracaoMinutos);
    }

    public ModeloUnha getModelo() {
        return modelo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public UUID getId() {
        return id;
    }

    protected Agendamento() {
        // Construtor protegido para uso do JPA
    }

    public boolean conflitoHorario(Agendamento outroHorario) {
        return this.inicio.isBefore(outroHorario.getFim()) && outroHorario.inicio.isBefore(getFim());
    }

    public boolean horarioDeTrabalho() {
        int diaDaSemana = inicio.getDayOfWeek().getValue(); // 1 = Segunda-feira, 7 = Domingo
        boolean diaPermitido = (diaDaSemana >= 2 && diaDaSemana <= 6); // Terça-feira a Sábado
        boolean horarioPermitido = !inicio.toLocalTime().isBefore(java.time.LocalTime.of(8, 0));
        boolean horarioFinalPermitido = !getFim().toLocalTime().isAfter(java.time.LocalTime.of(19, 0)); // Até as 19h
        return diaPermitido && horarioPermitido && horarioFinalPermitido;
    }
}
