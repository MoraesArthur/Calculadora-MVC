package br.com.arthurdemoraes;

import br.com.arthurdemoraes.controller.CalculadoraController;
import br.com.arthurdemoraes.service.OperacaoService;
import br.com.arthurdemoraes.view.CalculadoraView;

public class Main {
    public static void main(String[] args) {
        CalculadoraView view = new CalculadoraView();
        OperacaoService operacaoService = new OperacaoService();
        CalculadoraController controller = new CalculadoraController(view, operacaoService);

        controller.iniciar();
    }
}