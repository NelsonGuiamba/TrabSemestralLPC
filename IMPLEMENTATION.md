# Implementation Guide

## Completed Components

### Phase 1: Base Project Setup ✓
- [x] Maven configuration with all dependencies (JavaFX, RichTextFX, Jackson, OkHttp)
- [x] Project structure with all packages (app, ui, lexer, ai, file, config, util)
- [x] Application launcher (Launcher.java)

### Phase 2: Lexical Analyzer Core ✓
- [x] **Lexer.java** - Main scanner with character-by-character analysis
  - Supports all Mini Pascal tokens
  - Error recovery mechanism
  - Line and column tracking
  - Handles strings, numbers, identifiers, keywords, operators, delimiters
  
- [x] **Token.java** - Token representation with lexeme, type, line, column
- [x] **TokenType.java** - Enum for all token types
- [x] **LexicalError.java** - Error representation with line, column, message
- [x] **PascalKeywords.java** - Mini Pascal keyword management

### Phase 3: User Interface ✓
- [x] **MainWindow.java** - Main application window with:
  - Menu bar (File, Edit, Run, Settings)
  - Toolbar with quick actions
  - Editor pane
  - Token table
  - Error panel
  - Status bar

- [x] **EditorPane.java** - Simple text editor
- [x] **SyntaxHighlightingEditorPane.java** - Rich editor with syntax highlighting
- [x] **TokenTableView.java** - Table displaying recognized tokens
- [x] **ErrorPanel.java** - Panel displaying lexical errors

### Phase 4: AI Integration ✓
- [x] **AIService.java** - Interface for AI providers
- [x] **AIResponse.java** - Response model
- [x] **PromptBuilder.java** - Restrictive prompts for lexical-only analysis
- [x] **OpenAIProvider.java** - OpenAI GPT integration
- [x] **AnthropicProvider.java** - Anthropic Claude integration
- [x] **GeminiProvider.java** - Google Gemini integration

### Phase 5: Configuration & File Operations ✓
- [x] **FileManager.java** - File I/O operations
- [x] **AppConfig.java** - Configuration model
- [x] **ConfigManager.java** - Persistence to JSON
- [x] **SettingsDialog.java** - UI for configuration

### Phase 6: Testing ✓
- [x] **LexerTest.java** - Comprehensive unit tests for lexer
  - Token recognition tests
  - Error detection tests
  - Line/column tracking tests
  - Complex program tests

### Phase 7: Resources
- [x] **styles.css** - Application styling
- [x] **README.md** - Complete documentation
- [x] **Sample files** - valid_example.pas and invalid_example.pas

## How to Use

### Building the Project
```bash
cd /home/nelson/IdeaProjects/TrabSemestralLPC
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
./mvnw clean package -DskipTests
```

### Running the Application
```bash
./mvnw javafx:run
```

### Running Tests
```bash
./mvnw test
```

## Feature Checklist

### Core Features
- [x] JavaFX-based GUI
- [x] Code editor with text editing
- [x] File open/save operations
- [x] Lexical analysis with character-by-character scanning
- [x] Token display in table format
- [x] Error detection and display
- [x] Error recovery (continues after first error)

### UI Features
- [x] Menu bar with File, Edit, Run, Settings
- [x] Toolbar with buttons
- [x] Text editor
- [x] Token table with 4 columns (Lexeme, Type, Line, Column)
- [x] Error panel with details
- [x] Status bar

### Lexer Features
- [x] Recognizes all Mini Pascal keywords
- [x] Distinguishes between keywords and identifiers
- [x] Parses numbers and character constants
- [x] Handles operators and delimiters
- [x] Detects invalid tokens
- [x] Error recovery (doesn't stop on first error)
- [x] Tracks line and column positions

### Advanced Features
- [x] Syntax highlighting with RichTextFX
- [x] AI integration with 3 providers
- [x] Configuration persistence
- [x] Settings dialog
- [x] Unit tests

## Mini Pascal Token Types Supported

### Literals
- Integers: `123`, `456`, etc.
- Characters: `'a'`, `'1'`, etc.
- Booleans: `true`, `false`

### Keywords (22 total)
`program`, `var`, `begin`, `end`, `if`, `then`, `else`, `while`, `do`, `array`, `of`, `read`, `write`, `integer`, `char`, `boolean`, `div`, `or`, `and`, `not`, `function`, `procedure`

### Operators (10 types)
`+`, `-`, `*`, `=`, `<>`, `<`, `>`, `<=`, `>=`, `:=`

### Delimiters (9 types)
`(`, `)`, `[`, `]`, `.`, `,`, `;`, `:`, `..`

### Other
- Identifiers (start with letter, contain letters/digits/underscore)
- Invalid tokens (error recovery)

## AI Integration

### Supported Providers
1. **OpenAI** (GPT-3.5, GPT-4, etc.)
2. **Anthropic** (Claude 3 Sonnet, etc.)
3. **Google Gemini** (Gemini 2.5 Flash, etc.)

### Features
- Lexical error analysis
- Correction suggestions
- Keyword identification
- Error explanations

### Configuration
Settings saved to: `~/.mini-pascal-lexer/config.json`

## Error Recovery Strategy

The lexer implements robust error recovery:

1. **Invalid characters** - Reported but don't stop scanning
2. **Identifiers starting with digits** - Flagged as error but parsing continues
3. **Unterminated strings** - Error reported, continues at next line
4. **Invalid operators** - Each character treated separately

This allows users to see all errors in their code at once, rather than fixing one and re-analyzing.

## Known Limitations

- No parser or semantic analyzer
- No code execution
- No autocomplete
- Single file editing only
- Comments not supported in base lexer (can be added)

## Architecture Notes

The application follows a simplified MVC pattern:

### Models
- Token, TokenType, LexicalError
- AppConfig
- AIResponse

### Views
- MainWindow
- EditorPane / SyntaxHighlightingEditorPane
- TokenTableView
- ErrorPanel
- SettingsDialog

### Controllers
- Lexer (implements analysis logic)
- FileManager (handles file operations)
- ConfigManager (manages settings)
- AIService implementations

## Future Enhancements

1. Comment support in lexer
2. Syntax highlighting improvements
3. Recent files list
4. Theme customization
5. Parser implementation
6. Autocomplete for keywords
7. Bookmarks and navigation
8. Search and replace functionality

## Troubleshooting

### JAVA_HOME not set
```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
```

### Maven build fails
```bash
./mvnw clean install -U
```

### GUI not appearing
Check that JavaFX libraries are properly downloaded:
```bash
./mvnw dependency:tree | grep javafx
```

### No AI suggestions
1. Check API key in Settings
2. Verify internet connection
3. Test connection button in Settings
4. Check API provider status online

## Development Notes

- All string handling supports Unicode
- Line/column numbers are 1-based
- EOF token added automatically at end
- Syntax highlighting uses RichTextFX 0.11.0
- HTTP timeout: 30 seconds for AI requests
- Configuration uses JSON format with Jackson
