package br.com.arthurdemoraes.service;

import br.com.arthurdemoraes.model.Operacao;
import org.reflections.Reflections;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class OperacaoService {
    public List<Operacao> carregarOperacoes() {
        List<Operacao> operacoes = new ArrayList<>();
        Reflections reflections = new Reflections("br.com.arthurdemoraes.model");

        Set<Class<? extends Operacao>> classes = reflections.getSubTypesOf(Operacao.class);

        for (Class<? extends Operacao> clazz : classes) {
            try {
                operacoes.add(clazz.getDeclaredConstructor().newInstance());
            } catch (Exception e) {
                System.err.println("Erro ao instanciar a classe de operação: " + clazz.getName());
                e.printStackTrace();
            }
        }
        operacoes.sort(Comparator.comparing(Operacao::getNome));
        return operacoes;
    }
}