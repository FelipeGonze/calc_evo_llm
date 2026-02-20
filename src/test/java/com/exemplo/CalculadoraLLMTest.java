package com.exemplo;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculadoraLLMTest {

    private Calculadora calculadora;

    @Before
    public void setUp() {
        calculadora = new Calculadora();
    }

    // ---------- Testes para somar ----------

    @Test
    public void testSomar_PositiveNumbers() {
        int resultado = calculadora.somar(10, 5);
        assertEquals(15, resultado);
    }

    @Test
    public void testSomar_NegativeNumbers() {
        int resultado = calculadora.somar(-4, -6);
        assertEquals(-10, resultado);
    }

    @Test
    public void testSomar_Zero() {
        int resultado = calculadora.somar(0, 7);
        assertEquals(7, resultado);
    }

    // ---------- Testes para subtrair (Branch Coverage) ----------

    @Test
    public void testSubtrair_BranchTrue_aMenorQueB() {
        // Cobre o branch: if (a < b)
        int resultado = calculadora.subtrair(3, 10);
        assertEquals(7, resultado); // b - a
    }

    @Test
    public void testSubtrair_BranchFalse_aMaiorQueB() {
        // Cobre o branch: else
        int resultado = calculadora.subtrair(10, 3);
        assertEquals(7, resultado); // a - b
    }

    @Test
    public void testSubtrair_BranchFalse_aIgualB() {
        // Caso de borda: a == b (também cai no branch false)
        int resultado = calculadora.subtrair(5, 5);
        assertEquals(0, resultado);
    }

    @Test
    public void testSubtrair_NegativeValues_TrueBranch() {
        // -10 < -2 → true
        int resultado = calculadora.subtrair(-10, -2);
        assertEquals(8, resultado); // b - a = -2 - (-10)
    }

    @Test
    public void testSubtrair_NegativeValues_FalseBranch() {
        // -2 < -10 → false
        int resultado = calculadora.subtrair(-2, -10);
        assertEquals(8, resultado); // a - b = -2 - (-10)
    }
}