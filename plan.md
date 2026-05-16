# Plano do Projeto — Mini Pascal Lexical Analyzer (Java + JavaFX)

## 1. Objetivo do Sistema

Desenvolver uma aplicação desktop em JavaFX capaz de:

* Abrir e editar código Mini-Pascal
* Fazer análise léxica
* Exibir tokens e classes numa tabela
* Detectar erros léxicos
* Recuperar parcialmente de erros para continuar análise
* Usar IA opcionalmente para:

  * sugerir correções
  * explicar erros
  * identificar possíveis tokens pretendidos
* Suportar APIs:

  * OpenAI
  * Anthropic
  * Google

O sistema NÃO precisa:

* explorer de projetos
* compilador
* parser sintático
* geração de código
* múltiplos ficheiros abertos

---

# 2. Stack Tecnológica

## Linguagem

* Java 21

## GUI

* JavaFX

## Build Tool

* Maven

## Bibliotecas sugeridas

### Syntax Highlighting

Escolha recomendada:

* RichTextFX

Alternativa:

* CodeArea do RichTextFX

## JSON

* Jackson ou Gson

## HTTP

* OkHttp

---

# 3. Estrutura do Projeto

```text
mini-pascal-lexer/
│
├── src/main/java/
│
├── app/
│   ├── Main.java
│   ├── AppLauncher.java
│
├── ui/
│   ├── MainWindow.java
│   ├── EditorPane.java
│   ├── TokenTableView.java
│   ├── MenuBarFactory.java
│   ├── SettingsDialog.java
│   └── ErrorPanel.java
│
├── lexer/
│   ├── Lexer.java
│   ├── Token.java
│   ├── TokenType.java
│   ├── LexerState.java
│   ├── LexicalError.java
│   ├── ErrorRecovery.java
│   └── PascalKeywords.java
│
├── ai/
│   ├── AIService.java
│   ├── OpenAIProvider.java
│   ├── AnthropicProvider.java
│   ├── GeminiProvider.java
│   ├── PromptBuilder.java
│   └── AIResponse.java
│
├── file/
│   ├── FileManager.java
│   └── RecentFilesManager.java
│
├── config/
│   ├── AppConfig.java
│   ├── ConfigManager.java
│   └── SecureTokenStorage.java
│
└── util/
    ├── RegexUtils.java
    ├── PositionTracker.java
    └── ThemeManager.java
```

---

# 4. Interface Gráfica

## Layout Principal

```text
+------------------------------------------------------+
| MenuBar                                               |
+------------------------------------------------------+
| Toolbar: [Run] [Open] [Save]                         |
+------------------------------------------------------+
|                                                       |
|   Code Editor (Syntax Highlighting)                  |
|                                                       |
+------------------------------------------------------+
| Token Table                                           |
|------------------------------------------------------|
| Lexeme | Token Type | Line | Column                  |
+------------------------------------------------------+
| Errors / AI Suggestions                               |
+------------------------------------------------------+
```

---

# 5. Funcionalidades da Interface

## Menu

### File

* Open
* Save
* Save As
* Exit

### Edit

* Undo
* Redo
* Cut
* Copy
* Paste

### Run

* Analyze Lexically

### Settings

* AI Provider
* API Token
* Model

---

# 6. Syntax Highlighting

## Keywords

Destacar:

```pascal
program
begin
end
if
then
else
while
do
var
array
integer
char
boolean
read
write
```

## Outros destaques

| Tipo          | Cor      |
| ------------- | -------- |
| Keywords      | Azul     |
| Strings/Chars | Verde    |
| Números       | Laranja  |
| Comentários   | Cinza    |
| Operadores    | Roxo     |
| Erros         | Vermelho |

---

# 7. Design do Lexer

## Estratégia

Implementar:

* DFA/manual scanner
* character-by-character scanning

Evitar:

* regex gigante única

---

# 8. Classes Principais do Lexer

## Token

```java
class Token {
    String lexeme;
    TokenType type;
    int line;
    int column;
}
```

---

## TokenType

```java
enum TokenType {
    IDENTIFIER,
    INTEGER_CONST,
    CHAR_CONST,

    KEYWORD,
    OPERATOR,
    DELIMITER,

    BOOLEAN_CONST,

    INVALID_TOKEN,
    EOF
}
```

---

# 9. Fluxo do Lexer

## Pipeline

```text
Source Code
   ↓
Character Scanner
   ↓
Token Builder
   ↓
Token Validation
   ↓
Error Recovery
   ↓
Token List
```

---

# 10. Tokens Suportados

## Keywords

```text
program
var
begin
end
if
then
else
while
do
array
of
read
write
integer
char
boolean
div
or
and
not
true
false
```

---

## Operadores

```text
+
-
*
=
<>
<
>
<=
>=
:=
```

---

## Delimitadores

```text
(
)
[
]
.
,
;
:
..
```

---

# 11. Estratégia de Error Recovery

O lexer NÃO deve parar no primeiro erro.

## Exemplos

### Token inválido

```pascal
abc@
```

Resultado:

| Token | Tipo          |
| ----- | ------------- |
| abc   | IDENTIFIER    |
| @     | INVALID_TOKEN |

---

## String mal formada

```pascal
'abc
```

Erro:

* Unterminated character constant

Continuar leitura na próxima linha.

---

# 12. Painel de Erros

## Mostrar:

| Linha | Coluna | Mensagem           |
| ----- | ------ | ------------------ |
| 5     | 12     | Invalid symbol '@' |

---

# 13. Integração com IA

## Objetivo

IA NÃO faz parsing.

IA apenas:

* sugere correções léxicas
* identifica possíveis keywords
* explica erro

---

# 14. Prompt Restritivo

O prompt deve limitar claramente a IA:

```text
You are a lexical analysis assistant.

Only analyze lexical errors in Mini Pascal.

Do not discuss syntax trees, parsing, semantic analysis or code execution.

Focus strictly on:
- invalid tokens
- malformed identifiers
- malformed constants
- invalid symbols
- possible keyword corrections
```

---

# 15. Casos de Uso da IA

## Exemplo 1

Entrada:

```pascal
begn
```

IA:

```text
Possibly intended keyword: begin
```

---

## Exemplo 2

Entrada:

```pascal
12abc
```

IA:

```text
Invalid identifier format.
Identifiers cannot start with digits.
```

---

# 16. Providers de IA

## Interface comum

```java
interface AIService {
    AIResponse analyzeLexicalError(String codeFragment);
}
```

---

## Providers

### OpenAI

Usar:

* GPT-4.1-mini
* GPT-5-mini

### Anthropic

Usar:

* Claude Sonnet

### Google

Usar:

* Gemini 2.5 Flash

---

# 17. Configuração da API

## Tela Settings

Campos:

| Campo     | Tipo          |
| --------- | ------------- |
| Provider  | ComboBox      |
| API Token | PasswordField |
| Model     | TextField     |

---

## Armazenamento

Guardar:

* local config file
* preferencialmente encrypted

Exemplo:

```text
~/.mini-pascal-lexer/config.json
```

---

# 18. Fluxo do Botão RUN

```text
Click Run
   ↓
Read editor text
   ↓
Execute Lexer
   ↓
Populate Token Table
   ↓
Populate Error Panel
   ↓
If AI enabled:
    analyze lexical errors
```

---

# 19. Tabela de Tokens

## Colunas

| Lexeme | Type | Line | Column |

---

# 20. Casos de Teste Importantes

## Código válido

```pascal
program test;
var x : integer;
begin
  x := 10;
end.
```

---

## Identificador inválido

```pascal
1abc
```

---

## Símbolo inválido

```pascal
x @ y
```

---

## String inválida

```pascal
'hello
```

---

## Operador inválido

```pascal
:==
```

---

# 21. Melhorias Futuras (Opcional)

## Não implementar agora

* parser sintático
* AST
* semantic analyzer
* autocomplete
* execução de código
* múltiplos separadores
* tabs de ficheiros

---

# 22. Plano de Implementação por Fases

## Fase 1

Base do projeto:

* JavaFX
* editor
* menu
* abrir/salvar

---

## Fase 2

Syntax highlighting

---

## Fase 3

Implementação do lexer:

* scanner
* tokenização
* tabela

---

## Fase 4

Sistema de erros

---

## Fase 5

Undo/Redo

---

## Fase 6

Integração IA

---

## Fase 7

Configurações e persistência

---

# 23. Arquitetura Recomendada

Usar padrão:

```text
MVC simplificado
```

## Model

* Token
* LexicalError
* Config

## View

* JavaFX panes

## Controller

* LexerController
* EditorController
* AIController

---

# 24. Critérios de Avaliação que o Projeto Cobre

| Requisito             | Coberto |
| --------------------- | ------- |
| Interface gráfica     | Sim     |
| Abrir código fonte    | Sim     |
| Exibir tokens         | Sim     |
| Deteção de erros      | Sim     |
| Recuperação de erros  | Sim     |
| IA para correções     | Sim     |
| Continuação após erro | Sim     |

---

# 25. Resultado Esperado

Aplicação semelhante a um mini IDE:

* editor simples
* syntax highlighting
* execução da análise léxica
* tabela de tokens
* painel de erros
* sugestões inteligentes opcionais via IA
* arquitetura modular e extensível para parser futuro
