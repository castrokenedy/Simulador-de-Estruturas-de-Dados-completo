package com.simulador.model;

// Implementamos Comparable para ensinar o Java a ordenar nossos chamados por prioridade
public class Chamado implements Comparable<Chamado> {
    
    private int id;
    private String descricao;
    private int prioridade; // 1 = Baixa, 2 = Média, 3 = Alta (quanto maior, mais urgente)

    // Construtor
    public Chamado(int id, String descricao, int prioridade) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public int getPrioridade() { return prioridade; }

    // Este método é obrigatório por causa do 'Comparable'. 
    // Ele diz à Fila de Prioridade como organizar os objetos.
    @Override
    public int compareTo(Chamado outro) {
        // Queremos que a maior prioridade (3) saia primeiro.
        // Se invertermos a subtração (outro - este), o Java cria uma fila Decrescente.
        return Integer.compare(outro.getPrioridade(), this.prioridade);
    }

    // Um método auxiliar para imprimir o chamado bonitinho
    @Override
    public String toString() {
        String pTexto = (prioridade == 3) ? "ALTA" : (prioridade == 2) ? "MÉDIA" : "BAIXA";
        return "Chamado #" + id + " [" + pTexto + "] -> " + descricao;
    }

    public Chamado getZero() {
        // TODO Auto-generated method stub  
        throw new UnsupportedOperationException("Unimplemented method 'getZero'");
    }
}
