package com.Iniflex.Iniflex.model;

import java.time.DateTimeException;
import java.time.LocalDate;

public class DataNascimento {
    private LocalDate dataNascimento;

    /**
    * @param dia Dia de nascimento funcionario
    * @param mes Mes de nascimento funcionario
    * @param ano Ano de nascimento funcionario
    */
    public DataNascimento(int dia, int mes, int ano){
        try {
            this.dataNascimento = LocalDate.of(ano, mes, dia);
        } catch (DateTimeException error) {
            System.out.println("Data inválida!");
        }
    }

     public LocalDate getDataNascimento() {
        return dataNascimento;
    }

}
