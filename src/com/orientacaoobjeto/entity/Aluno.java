package com.orientacaoobjeto.entity;

/**
 * Classe que representa a entidade Aluno.
 *
 * Responsabilidades desta classe:
 * - Armazenar os dados do aluno.
 * - Garantir a integridade das notas (encapsulamento).
 * - Validar regras de negócio relacionadas às notas.
 * - Calcular a média do aluno.
 */
public class Aluno {

    // Nome do aluno
    private String nome;

    // Vetor que armazena as notas do aluno
    private double[] notas;

    // Controla a posição atual de inserção no vetor de notas
    private int indiceInterno = 0;

    // Quantidade total de notas esperadas
    private int quantidadeNotas;

    /**
     * Construtor da classe Aluno.
     *
     * @param nome Nome do aluno
     * @param quantidadeNotas Quantidade de provas realizadas pelo aluno
     */
    public Aluno(String nome, int quantidadeNotas) {
        this.nome = nome;
        this.quantidadeNotas = quantidadeNotas;
        this.notas = new double[quantidadeNotas];
    }

    /**
     * Adiciona uma nota ao aluno.
     *
     * Regras:
     * - A nota deve estar entre 0 e 10.
     * - Não pode ultrapassar a quantidade de notas definida.
     *
     * @param nota Valor da nota a ser adicionada
     * @throws IllegalArgumentException caso a nota seja inválida
     */
    public void adicionarNota(double nota) {

        // Validação do valor da nota
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota inválida. Digite um valor entre 0 e 10.");
        }

        // Validação do limite de notas
        if (indiceInterno == notas.length) {
            throw new IllegalArgumentException("Quantidade máxima de notas já atingida.");
        }

        // Armazena a nota e avança o índice
        notas[indiceInterno] = nota;
        indiceInterno++;
    }

    /**
     * Calcula a média das notas do aluno.
     *
     * @return média das notas cadastradas
     */
    public double calcularMedia() {

        double soma = 0;

        for (int i = 0; i < indiceInterno; i++) {
            soma += notas[i];
        }

        return soma / indiceInterno;
    }

    /**
     * Retorna o nome do aluno.
     *
     * @return nome do aluno
     */
    public String getNome() {
        return nome;
    }
}

