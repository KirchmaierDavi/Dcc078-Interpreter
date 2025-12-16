package com.decorator.interpreter;

public class ExpressaoCargo implements Expressao {
    private String cargo;

    public ExpressaoCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public boolean interpretar(Membro membro) {
        return membro.getCargo().equalsIgnoreCase(cargo);
    }
}

