package br.edu.operacoes;

// Classe abstrata: não pode ser instanciada, serve de modelo para as operações
public abstract class OperacaoMatematica {

    // Método abstrato: cada subclasse define como o cálculo é feito
    public abstract double calcular(double a, double b) throws Exception;
}