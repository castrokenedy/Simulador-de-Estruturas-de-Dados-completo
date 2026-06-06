package com.simulador;

import com.simulador.model.Chamado;
import com.simulador.service.GerenciadorChamados;

public class Main {
    public static void main(String[] args) {
        
        GerenciadorChamados simulador = new GerenciadorChamados();

        System.out.println("=== 1. ENTRADA DE DADOS ===");
        simulador.receberChamado(new Chamado(150, "Troca de toner do RH", 1));
        simulador.receberChamado(new Chamado(200, "Internet caiu na diretoria", 3)); // Alta
        simulador.receberChamado(new Chamado(100, "Configurar ramal telefônico", 1));

        System.out.println("\n=== 2. PROCESSANDO ATENDIMENTOS ===");
        simulador.atenderProximo(); // Vai atender o 200 (Alta)
        simulador.atenderProximo(); // Vai atender o 150 (Média/ID maior)
        simulador.atenderProximo(); // Vai atender o 100

        System.out.println("\n=== 3. TESTANDO ÍNDICE DE BUSCA (ÁRVORE BINÁRIA) ===");
        // Vamos testar buscar o chamado 150 e o chamado 999 (que não existe)
        simulador.pesquisarChamadoNoHistórico(150);
        simulador.pesquisarChamadoNoHistórico(999);
    }
}