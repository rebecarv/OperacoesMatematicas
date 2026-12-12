package br.edu.operacoes;

// Exceção personalizada (checked), pois estende Exception
public class DivisaoPorZeroException extends Exception {

    // Evita o aviso de "serialVersionUID" no VS Code/Eclipse
    private static final long serialVersionUID = 1L;

    public DivisaoPorZeroException() {
        super("Não é possível dividir por zero.");
    }
}