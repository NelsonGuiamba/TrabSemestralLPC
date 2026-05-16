package com.example.trabsemestrallpc.lexer;

import java.util.ArrayList;
import java.util.List;

/**
 * Mini Pascal Lexical Analyzer.
 * Performs character-by-character scanning with error recovery.
 */
public class Lexer {
    private final String source;
    private final List<Token> tokens;
    private final List<LexicalError> errors;
    private int position;
    private int line;
    private int column;
    private int tokenStartColumn;

    public Lexer(String source) {
        this.source = source != null ? source : "";
        this.tokens = new ArrayList<>();
        this.errors = new ArrayList<>();
        this.position = 0;
        this.line = 1;
        this.column = 1;
        this.tokenStartColumn = 1;
    }

    /**
     * Performs the lexical analysis.
     *
     * @return A list of tokens found in the source
     */
    public List<Token> tokenize() {
        tokens.clear();
        errors.clear();
        position = 0;
        line = 1;
        column = 1;

        while (position < source.length()) {
            skipWhitespace();
            if (position >= source.length()) break;

            char current = currentChar();

            // Comments - Mini Pascal doesn't have comments in the spec, but handling for future
            if (current == '{') {
                skipComment();
                continue;
            }

            // String/Character constants
            if (current == '\'') {
                scanCharConstant();
                continue;
            }

            // Numbers
            if (Character.isDigit(current)) {
                scanNumber();
                continue;
            }

            // Identifiers and keywords
            if (Character.isLetter(current)) {
                scanIdentifierOrKeyword();
                continue;
            }

            // Operators and delimiters
            if (scanOperatorOrDelimiter()) {
                continue;
            }

            // Invalid character
            addError(String.valueOf(current), "Caractere inválido: '" + current + "'");
            advance();
        }

        // Add EOF token
        tokens.add(new Token("", TokenType.EOF, line, column));
        return tokens;
    }

    private void skipWhitespace() {
        while (position < source.length() && Character.isWhitespace(currentChar())) {
            if (currentChar() == '\n') {
                line++;
                column = 1;
            } else {
                column++;
            }
            position++;
        }
    }

    private void skipComment() {
        // Skip opening {
        advance();
        while (position < source.length() && currentChar() != '}') {
            if (currentChar() == '\n') {
                line++;
                column = 1;
            }
            position++;
        }
        if (position < source.length()) {
            advance(); // Skip closing }
        }
    }

    private void scanCharConstant() {
        int startLine = line;
        int startColumn = column;
        StringBuilder lexeme = new StringBuilder();
        lexeme.append(currentChar()); // Opening quote
        advance();

        // Read all characters until closing quote
        StringBuilder content = new StringBuilder();
        
        while (position < source.length() && currentChar() != '\'') {
            if (currentChar() == '\n') {
                line++;
                column = 1;
            }
            content.append(currentChar());
            lexeme.append(currentChar());
            position++;
        }

        // Check for closing quote
        if (position >= source.length()) {
            addError(lexeme.toString(), "Constante de caractere não terminada");
            return;
        }

        // Add closing quote
        lexeme.append(currentChar());
        advance();

        // Validate content
        if (content.length() == 0) {
            // Empty constant ''
            addError(lexeme.toString(), "Constante de caractere vazia");
            return;
        }

        // Check if all characters are valid (letter or digit)
        for (char c : content.toString().toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                addError(lexeme.toString(), "Caractere inválido na constante de caractere: '" + c + "'");
                return;
            }
        }

        // Valid character constant (single or multi-char string)
        tokens.add(new Token(lexeme.toString(), TokenType.CHAR_CONST, startLine, startColumn));
    }

    private void scanNumber() {
        int startLine = line;
        int startColumn = column;
        StringBuilder lexeme = new StringBuilder();

        while (position < source.length() && Character.isDigit(currentChar())) {
            lexeme.append(currentChar());
            advance();
        }

        // Check if identifier follows immediately (like 123abc - invalid)
        // Per Mini Pascal grammar: identifier cannot start with digit
        if (position < source.length() && Character.isLetter(currentChar())) {
            while (position < source.length() && Character.isLetterOrDigit(currentChar())) {
                lexeme.append(currentChar());
                advance();
            }
            addError(lexeme.toString(), "Formato de identificador inválido - não pode começar com dígito");
        } else {
            tokens.add(new Token(lexeme.toString(), TokenType.INTEGER_CONST, startLine, startColumn));
        }
    }

    private void scanIdentifierOrKeyword() {
        int startLine = line;
        int startColumn = column;
        StringBuilder lexeme = new StringBuilder();

        // Per Mini Pascal grammar: identifier ::= <letter> { <letter or digit> }
        // No underscores allowed
        while (position < source.length() && Character.isLetterOrDigit(currentChar())) {
            lexeme.append(currentChar());
            advance();
        }

        String identifier = lexeme.toString();
        
        // Check for boolean constants
        if ("true".equalsIgnoreCase(identifier) || "false".equalsIgnoreCase(identifier)) {
            tokens.add(new Token(identifier, TokenType.BOOLEAN_CONST, startLine, startColumn));
        } else if (PascalKeywords.isKeyword(identifier)) {
            tokens.add(new Token(identifier, TokenType.KEYWORD, startLine, startColumn));
        } else {
            tokens.add(new Token(identifier, TokenType.IDENTIFIER, startLine, startColumn));
        }
    }

    private boolean scanOperatorOrDelimiter() {
        int startLine = line;
        int startColumn = column;
        char current = currentChar();

        // Two-character operators
        if (position + 1 < source.length()) {
            String twoChar = source.substring(position, position + 2);
            
            if (isOperator(twoChar) || isDelimiter(twoChar)) {
                tokens.add(new Token(twoChar, 
                    isOperator(twoChar) ? TokenType.OPERATOR : TokenType.DELIMITER, 
                    startLine, startColumn));
                advance();
                advance();
                return true;
            }
        }

        // Single-character operators and delimiters
        if (isOperator(String.valueOf(current))) {
            tokens.add(new Token(String.valueOf(current), TokenType.OPERATOR, startLine, startColumn));
            advance();
            return true;
        }

        if (isDelimiter(String.valueOf(current))) {
            tokens.add(new Token(String.valueOf(current), TokenType.DELIMITER, startLine, startColumn));
            advance();
            return true;
        }

        return false;
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("=") ||
               s.equals("<>") || s.equals("<") || s.equals(">") || 
               s.equals("<=") || s.equals(">=") || s.equals(":=");
    }

    private boolean isDelimiter(String s) {
        return s.equals("(") || s.equals(")") || s.equals("[") || s.equals("]") ||
               s.equals(".") || s.equals(",") || s.equals(";") || s.equals(":") ||
               s.equals("..");
    }

    private void addError(String token, String message) {
        errors.add(new LexicalError(line, tokenStartColumn, message, token));
        tokens.add(new Token(token, TokenType.INVALID_TOKEN, line, tokenStartColumn));
    }

    private char currentChar() {
        if (position >= source.length()) {
            return '\0';
        }
        return source.charAt(position);
    }

    private void advance() {
        if (position < source.length()) {
            char ch = source.charAt(position);
            if (ch == '\n') {
                line++;
                column = 1;
            } else {
                column++;
            }
            position++;
            tokenStartColumn = column;
        }
    }

    public List<LexicalError> getErrors() {
        return errors;
    }

    public List<Token> getTokens() {
        return tokens;
    }
}
