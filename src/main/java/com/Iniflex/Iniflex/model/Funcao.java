package com.Iniflex.Iniflex.model;

public enum Funcao {
    OPERADOR("Operador"),
    COORDENADOR("Coordenador"),
    DIRETOR("Diretor"),
    CONTADOR("Contador"),
    ELETRICISTA("Eletricista"),
    GERENTE("Gerente"),
    RECEPCIONISTA("Recepcionista");

    private final String funcao;

    Funcao(String funcao) {
        this.funcao = funcao;
    }

    public String getFuncao() {
        return funcao;
    }
}
