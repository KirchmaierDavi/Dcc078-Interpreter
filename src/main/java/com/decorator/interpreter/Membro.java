package com.decorator.interpreter;

public class Membro {
    private String nome;
    private String cargo;

    public Membro(String nome, String cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }
}

