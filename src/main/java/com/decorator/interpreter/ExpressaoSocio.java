package com.decorator.interpreter;

public class ExpressaoSocio implements Expressao {
    private String socio;

    public ExpressaoSocio(String socio) {
        this.socio = socio;
    }

    @Override
    public boolean interpretar(Membro membro) {
        return membro.getNome().equalsIgnoreCase(socio);
    }
}

