package br.com.arthurdemoraes.view;

import br.com.arthurdemoraes.model.Operacao;
import java.util.List;
import java.util.Scanner;

public class CalculadoraView {
    private final Scanner leitor = new Scanner(System.in);

    public void mostrarMenu(List<Operacao> operacoes) {
        System.out.println("======================");
        System.out.println("Escolha a operação:");
        for (int i = 0; i < operacoes.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), operacoes.get(i).getNome());
        }
        System.out.println("======================");
    }

    public int lerOpcao() {
        return leitor.nextInt();
    }

    public double lerNumero(String mensagem) {
        System.out.println(mensagem);
        return leitor.nextDouble();
    }

    public void mostrarResultado(double resultado) {
        System.out.println(">> Resultado: " + resultado);
    }

    public void mostrarErro(String mensagem) {
        System.out.println("!! ERRO: " + mensagem);
    }
}