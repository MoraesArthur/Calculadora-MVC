package br.com.arthurdemoraes.model;

public class Soma implements Operacao {
    @Override
    public String getNome() {
        return "Soma";
    }

    @Override
    public double calcular(double a, double b) {
        return a + b;
    }
}