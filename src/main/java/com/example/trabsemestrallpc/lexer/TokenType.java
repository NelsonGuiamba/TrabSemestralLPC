package com.example.trabsemestrallpc.lexer;

/**
 * Enumeration of token types for Mini Pascal lexical analysis.
 */
public enum TokenType {
    // Constants
    IDENTIFIER,
    INTEGER_CONST,
    CHAR_CONST,
    BOOLEAN_CONST,

    // Keywords and operators
    KEYWORD,
    OPERATOR,
    DELIMITER,

    // Error
    INVALID_TOKEN,
    EOF
}
