package com.decorator.interpreter;

public class ExpressaoOu implements Expressao {
    private Expressao expressao1;
    private Expressao expressao2;

    public ExpressaoOu(Expressao expressao1, Expressao expressao2) {
        this.expressao1 = expressao1;
        this.expressao2 = expressao2;
    }

    @Override
    public boolean interpretar(Membro membro) {
        return expressao1.interpretar(membro) || expressao2.interpretar(membro);
    }
}

