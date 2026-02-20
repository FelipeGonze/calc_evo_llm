package com.exemplo;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculadoraLLM2Test {

    private Calculadora calculadora;

    @Before
    public void setUp() {
        calculadora = new Calculadora();
    }

    // =========================
    // Testes para somar
    // =========================

    @Test
    public void testSomar_ValoresPositivos() {
        assertEquals(8, calculadora.somar(3, 5));
    }

    @Test
    public void testSomar_ValoresNegativos() {
        assertEquals(-8, calculadora.somar(-3, -5));
    }

    @Test
    public void testSomar_PositiveAndNegative() {
        assertEquals(2, calculadora.somar(5, -3));
    }

    @Test
    public void testSomar_ComZero() {
        assertEquals(5, calculadora.somar(5, 0));
        assertEquals(-5, calculadora.somar(0, -5));
    }

    @Test
    public void testSomar_IntegerMaxValue_NoOverflow() {
        assertEquals(Integer.MAX_VALUE, calculadora.somar(Integer.MAX_VALUE, 0));
    }

    @Test
    public void testSomar_IntegerMinValue_NoOverflow() {
        assertEquals(Integer.MIN_VALUE, calculadora.somar(Integer.MIN_VALUE, 0));
    }

    @Test
    public void testSomar_OverflowPositivo() {
        int resultado = calculadora.somar(Integer.MAX_VALUE, 1);
        assertEquals(Integer.MIN_VALUE, resultado); // overflow esperado em int
    }

    @Test
    public void testSomar_OverflowNegativo() {
        int resultado = calculadora.somar(Integer.MIN_VALUE, -1);
        assertEquals(Integer.MAX_VALUE, resultado); // overflow esperado em int
    }

    // =========================
    // Testes para subtrair
    // =========================

    @Test
    public void testSubtrair_aMenorQueB() {
        assertEquals(7, calculadora.subtrair(3, 10)); // branch true
    }

    @Test
    public void testSubtrair_aMaiorQueB() {
        assertEquals(7, calculadora.subtrair(10, 3)); // branch false
    }

    @Test
    public void testSubtrair_aIgualB() {
        assertEquals(0, calculadora.subtrair(5, 5)); // borda igualdade
    }

    @Test
    public void testSubtrair_Negativos_TrueBranch() {
        assertEquals(8, calculadora.subtrair(-10, -2)); // -10 < -2
    }

    @Test
    public void testSubtrair_Negativos_FalseBranch() {
        assertEquals(8, calculadora.subtrair(-2, -10)); // -2 > -10
    }

    @Test
    public void testSubtrair_ComZero() {
        assertEquals(5, calculadora.subtrair(5, 0));
        assertEquals(5, calculadora.subtrair(0, 5)); // 0 < 5 → branch true
    }

    @Test
    public void testSubtrair_IntegerMaxMin() {
        assertEquals(Integer.MAX_VALUE, calculadora.subtrair(Integer.MAX_VALUE, 0));
        assertEquals(Integer.MAX_VALUE, calculadora.subtrair(0, Integer.MAX_VALUE));
    }

    @Test
    public void testSubtrair_OverflowCenario1() {
        int resultado = calculadora.subtrair(Integer.MIN_VALUE, 1);
        // Integer.MIN_VALUE < 1 → branch true → 1 - MIN_VALUE
        assertEquals(1 - Integer.MIN_VALUE, resultado);
    }

    @Test
    public void testSubtrair_OverflowCenario2() {
        int resultado = calculadora.subtrair(Integer.MAX_VALUE, -1);
        // MAX_VALUE > -1 → branch false → MAX_VALUE - (-1)
        assertEquals(Integer.MIN_VALUE, resultado); // overflow esperado
    }
}