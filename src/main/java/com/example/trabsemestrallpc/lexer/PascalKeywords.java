package com.example.trabsemestrallpc.lexer;

import java.util.HashSet;
import java.util.Set;

/**
 * Manages Mini Pascal keywords and reserved words.
 */
public class PascalKeywords {
    private static final Set<String> KEYWORDS = new HashSet<>();

    static {
        // Main keywords
        KEYWORDS.add("program");
        KEYWORDS.add("var");
        KEYWORDS.add("begin");
        KEYWORDS.add("end");
        KEYWORDS.add("if");
        KEYWORDS.add("then");
        KEYWORDS.add("else");
        KEYWORDS.add("while");
        KEYWORDS.add("do");
        KEYWORDS.add("array");
        KEYWORDS.add("of");
        KEYWORDS.add("read");
        KEYWORDS.add("write");
        KEYWORDS.add("integer");
        KEYWORDS.add("char");
        KEYWORDS.add("boolean");
        KEYWORDS.add("div");
        KEYWORDS.add("or");
        KEYWORDS.add("and");
        KEYWORDS.add("not");
        KEYWORDS.add("true");
        KEYWORDS.add("false");
        KEYWORDS.add("function");
        KEYWORDS.add("procedure");
    }

    /**
     * Checks if a word is a Mini Pascal keyword.
     *
     * @param word The word to check (case-insensitive)
     * @return true if the word is a keyword, false otherwise
     */
    public static boolean isKeyword(String word) {
        return KEYWORDS.contains(word.toLowerCase());
    }

    /**
     * Returns the set of all keywords.
     *
     * @return An unmodifiable set of keywords
     */
    public static Set<String> getKeywords() {
        return Set.copyOf(KEYWORDS);
    }
}
