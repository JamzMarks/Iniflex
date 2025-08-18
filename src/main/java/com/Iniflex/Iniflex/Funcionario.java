package com.Iniflex.Iniflex;

import java.math.BigDecimal;

import com.Iniflex.Iniflex.model.Funcao;

/**
    * @param args teste de parametro
*/
public class Funcionario extends Pessoa {
    private String funcao;
    private BigDecimal salario;

    public Funcionario(String nome, int dia, int mes, int ano, Funcao funcao, double long_salario){
        super(nome, dia, mes, ano);
        this.funcao = funcao.getFuncao();
        this.salario = BigDecimal.valueOf(long_salario);

    }
    public String getFuncao() {
        return funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    /**
    * @param porcentagem Porcentagem em decimal para atualizar o salario
    */
    public void setSalario(double porcentagem){
        BigDecimal newPorcentagem = BigDecimal.valueOf(porcentagem);
        BigDecimal newSalario = salario.multiply(BigDecimal.ONE.add(newPorcentagem));
        salario = newSalario;
    }

    /**
    * @param salarioMinimo Salario minimo em BigDecimal
    */
    public Float getQtdSalarioMinimo(BigDecimal salarioMinimo){
        return salario.divide(BigDecimal.valueOf(salarioMinimo.longValue())).floatValue();
    }

}