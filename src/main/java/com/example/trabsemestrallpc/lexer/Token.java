package com.example.trabsemestrallpc.lexer;

/**
 * Represents a token produced by the Mini Pascal lexer.
 */
public class Token {
    private final String lexeme;
    private final TokenType type;
    private final int line;
    private final int column;

    /**
     * Creates a new token.
     *
     * @param lexeme  The lexeme (text) of the token
     * @param type    The type of the token
     * @param line    The line number (1-based)
     * @param column  The column number (1-based)
     */
    public Token(String lexeme, TokenType type, int line, int column) {
        this.lexeme = lexeme;
        this.type = type;
        this.line = line;
        this.column = column;
    }

    public String getLexeme() {
        return lexeme;
    }

    public TokenType getType() {
        return type;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        return String.format("Token{lexeme='%s', type=%s, line=%d, column=%d}", 
                lexeme, type, line, column);
    }
}
