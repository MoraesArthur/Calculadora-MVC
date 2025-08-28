package br.com.arthurdemoraes.controller;

import br.com.arthurdemoraes.model.Operacao;
import br.com.arthurdemoraes.service.OperacaoService;
import br.com.arthurdemoraes.view.CalculadoraView;
import java.util.List;

public class CalculadoraController {
    private final CalculadoraView view;
    private final OperacaoService operacaoService;
    private final List<Operacao> operacoesDisponiveis;

    public CalculadoraController(CalculadoraView view, OperacaoService operacaoService) {
        this.view = view;
        this.operacaoService = operacaoService;
        this.operacoesDisponiveis = this.operacaoService.carregarOperacoes();
    }

    public void iniciar() {
        view.mostrarMenu(operacoesDisponiveis);
        int escolha = view.lerOpcao() - 1;

        if (escolha >= 0 && escolha < operacoesDisponiveis.size()) {
            Operacao selecionada = operacoesDisponiveis.get(escolha);

            double num1 = view.lerNumero("Primeiro número: ");
            double num2 = view.lerNumero("Segundo número: ");

            try {
                double resultado = selecionada.calcular(num1, num2);
                view.mostrarResultado(resultado);
            } catch (ArithmeticException e) {
                view.mostrarErro(e.getMessage());
            }
        } else {
            view.mostrarErro("Operação inválida.");
        }
    }
}