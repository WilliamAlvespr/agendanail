package com.agendafr.agenda;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    private UUID id;
    private String nomeCompleto;
    private String email;

    protected Cliente() {
        // Construtor protegido para uso do JPA
    }


    public Cliente(String nomeCompleto, String email) {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O email do cliente é obrigatório.");
        }
        this.id = UUID.randomUUID();
        this.nomeCompleto = nomeCompleto;
        this.email = email;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public UUID getId() {
        return id;
    }
}
