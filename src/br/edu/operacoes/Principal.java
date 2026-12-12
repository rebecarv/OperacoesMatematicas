package br.edu.operacoes;

public class Principal {
    public static void main(String[] args) {
        Soma soma = new Soma();
        Divisao divisao = new Divisao();

        // Soma
        System.out.println("Soma: 10 + 5 = " + soma.calcular(10, 5));

        // Divisões dentro do try-catch
        try {
            System.out.println("Divisão: 10 / 2 = " + divisao.calcular(10, 2));
            System.out.println("Divisão: 10 / 0 = " + divisao.calcular(10, 0));
        } catch (DivisaoPorZeroException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("Programa finalizado normalmente.");
    }
}