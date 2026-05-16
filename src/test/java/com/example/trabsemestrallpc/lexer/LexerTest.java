package com.example.trabsemestrallpc.lexer;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Mini Pascal Lexer.
 */
public class LexerTest {

    @Test
    public void testSimpleProgram() {
        String code = "program test; begin end.";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertNotNull(tokens);
        assertTrue(tokens.size() > 0);
        assertEquals(TokenType.KEYWORD, tokens.get(0).getType());
        assertEquals("program", tokens.get(0).getLexeme());
    }

    @Test
    public void testIdentifierAndKeywords() {
        String code = "var x begin";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.KEYWORD, tokens.get(0).getType());
        assertEquals("var", tokens.get(0).getLexeme());
        assertEquals(TokenType.IDENTIFIER, tokens.get(1).getType());
        assertEquals("x", tokens.get(1).getLexeme());
        assertEquals(TokenType.KEYWORD, tokens.get(2).getType());
        assertEquals("begin", tokens.get(2).getLexeme());
    }

    @Test
    public void testNumbers() {
        String code = "123 456";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.INTEGER_CONST, tokens.get(0).getType());
        assertEquals("123", tokens.get(0).getLexeme());
        assertEquals(TokenType.INTEGER_CONST, tokens.get(1).getType());
        assertEquals("456", tokens.get(1).getLexeme());
    }

    @Test
    public void testCharConstant() {
        String code = "'a' 'b'";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.CHAR_CONST, tokens.get(0).getType());
        assertEquals("'a'", tokens.get(0).getLexeme());
        assertEquals(TokenType.CHAR_CONST, tokens.get(1).getType());
        assertEquals("'b'", tokens.get(1).getLexeme());
    }

    @Test
    public void testOperators() {
        String code = "+ - * := <> <= >=";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertTrue(tokens.get(0).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(1).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(2).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(3).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(4).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(5).getType() == TokenType.OPERATOR);
        assertTrue(tokens.get(6).getType() == TokenType.OPERATOR);
    }

    @Test
    public void testDelimiters() {
        String code = "( ) [ ] . , ; :";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertTrue(tokens.get(0).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(1).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(2).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(3).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(4).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(5).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(6).getType() == TokenType.DELIMITER);
        assertTrue(tokens.get(7).getType() == TokenType.DELIMITER);
    }

    @Test
    public void testInvalidCharacter() {
        String code = "abc @ def";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.IDENTIFIER, tokens.get(0).getType());
        assertEquals("abc", tokens.get(0).getLexeme());
        assertEquals(TokenType.INVALID_TOKEN, tokens.get(1).getType());
        assertEquals("@", tokens.get(1).getLexeme());
        assertEquals(TokenType.IDENTIFIER, tokens.get(2).getType());
        assertEquals("def", tokens.get(2).getLexeme());
        
        List<LexicalError> errors = lexer.getErrors();
        assertEquals(1, errors.size());
    }

    @Test
    public void testInvalidIdentifierStartingWithDigit() {
        String code = "1abc";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.INVALID_TOKEN, tokens.get(0).getType());
        
        List<LexicalError> errors = lexer.getErrors();
        assertEquals(1, errors.size());
        assertTrue(errors.get(0).getMessage().contains("Invalid identifier format"));
    }

    @Test
    public void testUnterminatedCharConstant() {
        String code = "'abc";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.INVALID_TOKEN, tokens.get(0).getType());
        
        List<LexicalError> errors = lexer.getErrors();
        assertEquals(1, errors.size());
        assertTrue(errors.get(0).getMessage().contains("Unterminated"));
    }

    @Test
    public void testBooleanConstants() {
        String code = "true false";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.BOOLEAN_CONST, tokens.get(0).getType());
        assertEquals("true", tokens.get(0).getLexeme());
        assertEquals(TokenType.BOOLEAN_CONST, tokens.get(1).getType());
        assertEquals("false", tokens.get(1).getLexeme());
    }

    @Test
    public void testLineAndColumnNumbers() {
        String code = "var x\nbegin";
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(1, tokens.get(0).getLine());
        assertEquals(1, tokens.get(1).getLine());
        assertEquals(2, tokens.get(2).getLine());
    }

    @Test
    public void testComplexProgram() {
        String code = "program test;\n" +
                     "var x : integer;\n" +
                     "begin\n" +
                     "  x := 10;\n" +
                     "end.";
        
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();
        
        assertNotNull(tokens);
        assertTrue(tokens.size() > 10);
        assertEquals(0, lexer.getErrors().size());
    }
}
