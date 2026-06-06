package com.simulador.estruturas;

import com.simulador.model.Chamado;

// Representa cada ponto/nó da nossa árvore
public class No {
    // Cada nó guarda um chamado e tem ponteiros para os filhos à esquerda e à direita.
    public Chamado chamado;
    public No esquerda; // Ponteiro para nós com IDs menores
    public No direita;  // Ponteiro para nós com IDs maiores

    // Construtor para criar um novo nó com um chamado específico
    public No(Chamado chamado) {
        this.chamado = chamado;
        this.esquerda = null;
        this.direita = null;
    }
}