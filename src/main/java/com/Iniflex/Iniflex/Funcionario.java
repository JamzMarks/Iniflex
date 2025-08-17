package com.Iniflex.Iniflex;

import java.math.BigDecimal;

/**
    * @param args teste de parametro
*/
public class Funcionario extends Pessoa {
    private String funcao;
    private BigDecimal salario;

    public Funcionario(String nome, int data_nascimento, String funcao, double long_salario){
        super(nome, data_nascimento);
        this.funcao = funcao;
        this.salario = BigDecimal.valueOf(long_salario);

    }
    public String getFuncao() {
        return funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }
    public BigDecimal setSalario(BigDecimal porcentagem){
        BigDecimal newSalario = salario.multiply(BigDecimal.ONE.add(porcentagem));
        return newSalario;
    }

    public Float getQtdSalarioMinimo(BigDecimal salarioMinimo){
        return salario.divide(BigDecimal.valueOf(salarioMinimo.longValue())).floatValue();
    }

}