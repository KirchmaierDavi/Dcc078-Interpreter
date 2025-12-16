package com.decorator.interpreter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SindicatoInterpreterTest {

    @Test
    public void deveInterpretarSocio() {
        Expressao socio = new ExpressaoSocio("Joao");
        Membro membroJoao = new Membro("Joao", "Membro");
        Membro membroMaria = new Membro("Maria", "Membro");

        assertTrue(socio.interpretar(membroJoao));
        assertFalse(socio.interpretar(membroMaria));
    }

    @Test
    public void deveInterpretarCargo() {
        Expressao cargo = new ExpressaoCargo("Presidente");
        Membro presidente = new Membro("Carlos", "Presidente");
        Membro tesoureiro = new Membro("Ana", "Tesoureiro");

        assertTrue(cargo.interpretar(presidente));
        assertFalse(cargo.interpretar(tesoureiro));
    }

    @Test
    public void deveInterpretarExpressaoE() {
        Expressao socio = new ExpressaoSocio("Joao");
        Expressao cargo = new ExpressaoCargo("Presidente");
        Expressao expressao = new ExpressaoE(socio, cargo);

        Membro joaoPresidente = new Membro("Joao", "Presidente");
        Membro joaoTesoureiro = new Membro("Joao", "Tesoureiro");

        assertTrue(expressao.interpretar(joaoPresidente));
        assertFalse(expressao.interpretar(joaoTesoureiro));
    }

    @Test
    public void deveInterpretarExpressaoOu() {
        Expressao socio = new ExpressaoSocio("Joao");
        Expressao cargo = new ExpressaoCargo("Presidente");
        Expressao expressao = new ExpressaoOu(socio, cargo);

        Membro joaoMembro = new Membro("Joao", "Membro");
        Membro mariaPresidente = new Membro("Maria", "Presidente");
        Membro mariaTesoureiro = new Membro("Maria", "Tesoureiro");

        assertTrue(expressao.interpretar(joaoMembro));
        assertTrue(expressao.interpretar(mariaPresidente));
        assertFalse(expressao.interpretar(mariaTesoureiro));
    }
}

