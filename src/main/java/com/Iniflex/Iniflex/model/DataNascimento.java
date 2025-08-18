package com.Iniflex.Iniflex.model;

import java.time.DateTimeException;
import java.time.LocalDate;

public class DataNascimento {
    private LocalDate dataNascimento;

    /**
    * @param dia Dia de nascimento
    * @param mes Mes de nascimento
    * @param ano Ano de nascimento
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
