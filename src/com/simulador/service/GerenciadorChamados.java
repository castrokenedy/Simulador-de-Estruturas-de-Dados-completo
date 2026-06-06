package com.simulador.service;

import com.simulador.model.Chamado;
import com.simulador.estruturas.ArvoreBinaria; // Importando a árvore
import java.util.HashSet;
import java.util.LinkedList; // Importando a LinkedList
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class GerenciadorChamados {

    private Queue<Chamado> filaDeEspera = new PriorityQueue<>();
    private Set<Integer> idsCadastrados = new HashSet<>();
    
    // 🌟 NOVAS ESTRUTURAS PARA O HISTÓRICO:
    private List<Chamado> historicoAtendimentos = new LinkedList<>(); // Mantém a ordem exata de saída
    private ArvoreBinaria indiceArvore = new ArvoreBinaria(); // Indexador para buscas relâmpago

    public boolean receberChamado(Chamado chamado) {
        if (idsCadastrados.contains(chamado.getId())) {
            System.out.println("❌ Erro: O ID " + chamado.getId() + " já está em uso no sistema!");
            return false;
        }
        idsCadastrados.add(chamado.getId());
        filaDeEspera.add(chamado);
        System.out.println("📥 " + chamado + " deu entrada no sistema.");
        return true;
    }

    public void atenderProximo() {
        if (filaDeEspera.isEmpty()) {
            System.out.println("📭 Nenhum chamado na fila de espera no momento.");
            return;
        }

        Chamado proximo = filaDeEspera.poll();
        System.out.println("⚙️ Processando... Atendendo agora: " + proximo);
        
        // 🌟 ARQUIVANDO O CHAMADO NAS ESTRUTURAS DE HISTÓRICO:
        historicoAtendimentos.add(proximo); // Guarda na LinkedList
        indiceArvore.inserir(proximo);     // Indexa na Árvore Binária
        
        idsCadastrados.remove(proximo.getId());
    }

    // 🌟 NOVO MÉTODO: Busca rápida usando o índice da nossa árvore manual
    public void pesquisarChamadoNoHistórico(int id) {
        System.out.println("🔍 Buscando chamado #" + id + " na Árvore Binária...");
        Chamado resultado = indiceArvore.buscar(id);
        
        if (resultado != null) {
            System.out.println("🎉 Encontrado com sucesso! -> " + resultado);
        } else {
            System.out.println("⚠️ Chamado #" + id + " não consta no histórico de atendidos.");
        }
    }

    public void espiarProximo() {
        if (!filaDeEspera.isEmpty()) {
            System.out.println("👀 Próximo na linha de atendimento: " + filaDeEspera.peek());
        }
    }
}