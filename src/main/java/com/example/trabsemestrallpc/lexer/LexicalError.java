package com.example.trabsemestrallpc.lexer;

/**
 * Representa um erro léxico encontrado durante a análise.
 */
public class LexicalError {
    private final int line;
    private final int column;
    private final String message;
    private final String problemToken;

    /**
     * Cria um novo erro léxico.
     *
     * @param line         O número da linha onde o erro ocorreu (base 1)
     * @param column       O número da coluna onde o erro ocorreu (base 1)
     * @param message      A mensagem de erro
     * @param problemToken O token que causou o erro
     */
    public LexicalError(int line, int column, String message, String problemToken) {
        this.line = line;
        this.column = column;
        this.message = message;
        this.problemToken = problemToken;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public String getMessage() {
        return message;
    }

    public String getProblemToken() {
        return problemToken;
    }

    @Override
    public String toString() {
        return String.format("Erro na linha %d, coluna %d: %s (token: '%s')", 
                line, column, message, problemToken);
    }
}
