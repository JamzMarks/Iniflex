package com.Iniflex.Iniflex;

import java.time.LocalDate;

import com.Iniflex.Iniflex.model.DataNascimento;

public abstract class Pessoa {
    private String nome;
    private LocalDate data_nascimento;

    /**
     * Instância a Classe Pessoa
     * 
     * @param nome Nome da Pessoa
     * @param dia  Dia de nascimento
     * @param mes  Mes de nascimento
     * @param ano  Ano de nascimento
     */
    public Pessoa(String nome, int dia, int mes, int ano) {
        this.nome = nome;
        this.data_nascimento = new DataNascimento(dia, mes, ano).getDataNascimento();
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return data_nascimento;
    }
}