package com.exemplo;

public class Calculadora {
    public int somar(int a, int b) {
        return a + b;
    }

    public int subtrair(int a, int b) {
        if (a < b) {
            // Um branch condicional para o EvoSuite encontrar
            return b - a;
        }
        return a - b;
    }
}