package com.simulador.estruturas;

import com.simulador.model.Chamado;

public class ArvoreBinaria {
    private No raiz;

    // Método público para inserir um chamado na árvore
    public void inserir(Chamado chamado) {
        raiz = inserirRecursivo(raiz, chamado);
    }

    // Lógica para encaixar o nó no lugar certo baseado no ID
    private No inserirRecursivo(No atual, Chamado chamado) {
        if (atual == null) {
            return new No(chamado);
        }

        if (chamado.getId() < atual.chamado.getId()) {
            atual.esquerda = inserirRecursivo(atual.esquerda, chamado);
        } else if (chamado.getId() > atual.chamado.getId()) {
            atual.direita = inserirRecursivo(atual.direita, chamado);
        }

        return atual;
    }

    // Método público de BUSCA por ID (O coração da árvore!)
    public Chamado buscar(int id) {
        return buscarRecursivo(raiz, id);
    }

    private Chamado buscarRecursivo(No atual, int id) {
        // Se não achou ou a árvore está vazia
        if (atual == null) {
            return null;
        }

        // Se achou o ID correto
        if (id == atual.chamado.getId()) {
            return atual.chamado;
        }

        // Se o ID buscado for menor, vai para a esquerda. Se for maior, vai para a direita.
        return id < atual.chamado.getId() 
            ? buscarRecursivo(atual.esquerda, id) 
            : buscarRecursivo(atual.direita, id);
    }
}