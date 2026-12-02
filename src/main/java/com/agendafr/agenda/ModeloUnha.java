package com.agendafr.agenda;

public enum ModeloUnha {
    MODELO_1("Modelo 1", 60),
    MODELO_2("Modelo 2", 90);

    private final String nome;
    private final int duracaoMinutos;

    ModeloUnha(String nome, int duracaoMinutos) {
        this.nome = nome;
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }
}
