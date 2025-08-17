package com.Iniflex.Iniflex;

/**
    * @param args teste de parametro
*/
public abstract class Pessoa {
    private String nome;
    private int data_nascimento;

    public Pessoa(String nome, int data_nascimento) {
        this.nome = nome;
        this.data_nascimento = data_nascimento;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return data_nascimento;
    }

    
}