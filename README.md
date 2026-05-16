# Mini Pascal Lexical Analyzer

A JavaFX-based desktop application for lexical analysis of Mini Pascal code with optional AI assistance for error correction.

## Features

- **Code Editor** - Simple editor for writing Mini Pascal programs
- **Lexical Analysis** - Character-by-character scanner with comprehensive token recognition
- **Syntax Highlighting** - Color-coded highlighting for keywords, operators, delimiters, numbers, strings, and comments
- **Token Table** - Display of all recognized tokens with their types, line, and column numbers
- **Error Detection** - Identifies and reports lexical errors with error recovery
- **AI Assistance** - Optional integration with OpenAI, Anthropic (Claude), and Google Gemini for:
  - Suggesting corrections for lexical errors
  - Identifying possible keyword corrections
  - Explaining errors
- **File Operations** - Open, save, and save-as functionality
- **Undo/Redo** - Full edit history support

## Technology Stack

- **Language**: Java 21
- **GUI Framework**: JavaFX 21.0.6
- **Syntax Highlighting**: RichTextFX 0.11.0
- **JSON Processing**: Jackson Databind 2.17.0
- **HTTP Client**: OkHttp 4.11.0
- **Build Tool**: Maven

## Project Structure

```
src/main/java/com/example/trabsemestrallpc/
├── app/
│   └── Launcher.java              # Application entry point
├── ui/
│   ├── MainWindow.java            # Main application window
│   ├── EditorPane.java            # Simple text editor
│   ├── SyntaxHighlightingEditorPane.java  # Rich editor with highlighting
│   ├── TokenTableView.java        # Token display table
│   ├── ErrorPanel.java            # Error display panel
│   └── SettingsDialog.java        # Settings configuration dialog
├── lexer/
│   ├── Lexer.java                 # Main lexical analyzer
│   ├── Token.java                 # Token representation
│   ├── TokenType.java             # Token type enumeration
│   ├── LexicalError.java          # Error representation
│   └── PascalKeywords.java        # Mini Pascal keywords
├── ai/
│   ├── AIService.java             # AI service interface
│   ├── AIResponse.java            # AI response representation
│   ├── PromptBuilder.java         # Prompt construction
│   ├── OpenAIProvider.java        # OpenAI integration
│   ├── AnthropicProvider.java     # Claude API integration
│   └── GeminiProvider.java        # Google Gemini integration
├── file/
│   └── FileManager.java           # File I/O operations
├── config/
│   ├── AppConfig.java             # Configuration model
│   └── ConfigManager.java         # Configuration persistence
└── util/
    └── [Utility classes]
```

## Building and Running

### Prerequisites

- Java 21 JDK
- Maven 3.6+

### Build

```bash
./mvnw clean package
```

### Run

```bash
./mvnw javafx:run
```

Or run the JAR directly:

```bash
java -jar target/TrabSemestralLPC-1.0-SNAPSHOT.jar
```

## Mini Pascal Lexical Grammar

### Keywords

`program`, `var`, `begin`, `end`, `if`, `then`, `else`, `while`, `do`, `array`, `of`, `read`, `write`, `integer`, `char`, `boolean`, `div`, `or`, `and`, `not`, `true`, `false`, `function`, `procedure`

### Operators

`+`, `-`, `*`, `=`, `<>`, `<`, `>`, `<=`, `>=`, `:=`

### Delimiters

`(`, `)`, `[`, `]`, `.`, `,`, `;`, `:`, `..`

### Token Types

- **IDENTIFIER**: Variable names and identifiers (must start with letter)
- **INTEGER_CONST**: Numeric constants
- **CHAR_CONST**: Character constants in single quotes (e.g., `'a'`)
- **BOOLEAN_CONST**: `true` or `false`
- **KEYWORD**: Reserved words
- **OPERATOR**: Arithmetic and comparison operators
- **DELIMITER**: Punctuation and separators
- **INVALID_TOKEN**: Unrecognized symbols and malformed tokens

## Usage

1. **Open a file** - Click "Open" or use File → Open menu
2. **Write code** - Edit Mini Pascal code in the editor
3. **Analyze** - Click "Analyze" button or Run → Analyze Lexically
4. **Review results** - Check the token table and error panel below

## Error Recovery

The lexer continues analysis after encountering errors, allowing you to see multiple issues at once:

- Invalid characters are reported but don't stop scanning
- Identifiers starting with digits are flagged but continue
- Unterminated character constants are reported with recovery

## AI Configuration

To enable AI assistance:

1. Go to **Settings** → **Preferences**
2. Select an AI provider:
   - **OpenAI** - Requires GPT API key (model: gpt-3.5-turbo, gpt-4, etc.)
   - **Anthropic** - Requires Claude API key (model: claude-3-sonnet, etc.)
   - **Google Gemini** - Requires Gemini API key
3. Enter your API token
4. Optionally specify a custom model
5. Click "Save" and enable AI in your analysis

Configuration is saved to `~/.mini-pascal-lexer/config.json`

## Sample Programs

### Valid Mini Pascal Program

```pascal
program test;
var x : integer;
    y : char;
begin
  x := 10;
  y := 'a';
  if x > 5 then
    write(x)
  else
    write('Small')
end.
```

### Program with Errors

```pascal
program errors;
var x : integer;
begin
  x := 1abc;      { Error: identifier cannot start with digit }
  y @ z;          { Error: invalid symbol @ }
  str := 'abc     { Error: unterminated character constant }
end.
```

## Testing

Run the test suite:

```bash
./mvnw test
```

The test suite includes:
- Basic token recognition
- Keyword identification
- Number and character constant parsing
- Operator and delimiter recognition
- Error detection and recovery
- Line and column tracking

## Future Enhancements

- Syntax highlighting improvements with RichTextFX
- Autocomplete for keywords
- More sophisticated error recovery strategies
- Recent files manager
- Theme customization
- Parser and semantic analyzer
- Code execution simulation

## License

This project is part of a university assignment for the "Compiladores" course.

## Contact

For issues or questions, please refer to the project documentation or contact the development team.
