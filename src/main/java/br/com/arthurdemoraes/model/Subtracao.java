package br.com.arthurdemoraes.model;

public class Subtracao implements Operacao {
    @Override
    public String getNome() {
        return "Subtração";
    }

    @Override
    public double calcular(double a, double b) {
        return a - b;
    }
}