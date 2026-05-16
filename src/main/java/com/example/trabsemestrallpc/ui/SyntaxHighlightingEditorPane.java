package com.example.trabsemestrallpc.ui;

import javafx.application.Platform;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import org.fxmisc.richtext.CodeArea;
import org.fxmisc.richtext.LineNumberFactory;
import org.fxmisc.richtext.model.StyleSpans;
import org.fxmisc.richtext.model.StyleSpansBuilder;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Syntax highlighting editor for Mini Pascal (RichTextFX 0.11.2)
 */
public class SyntaxHighlightingEditorPane extends VBox {

    private final CodeArea codeArea;
    private final ExecutorService executorService;

    private static final String[] KEYWORDS = {
            "program", "var", "begin", "end", "if", "then", "else", "while", "do",
            "array", "of", "read", "write", "integer", "char", "boolean", "div",
            "or", "and", "not", "true", "false", "function", "procedure"
    };

    private static final String KEYWORD_PATTERN =
            "\\b(" + String.join("|", KEYWORDS) + ")\\b";

    private static final String OPERATOR_PATTERN =
            "(<=|>=|<>|:=|[+\\-*/=<>&|])";

    private static final String DELIMITER_PATTERN =
            "[()\\[\\]{}.,:;]";

    private static final String NUMBER_PATTERN =
            "\\b\\d+\\b";

    private static final String STRING_PATTERN =
            "'([^']*)'";

    private static final String COMMENT_PATTERN =
            "\\{[^}]*\\}";

    private static final Pattern PATTERN = Pattern.compile(
            "(?<KEYWORD>" + KEYWORD_PATTERN + ")"
                    + "|(?<OPERATOR>" + OPERATOR_PATTERN + ")"
                    + "|(?<DELIMITER>" + DELIMITER_PATTERN + ")"
                    + "|(?<NUMBER>" + NUMBER_PATTERN + ")"
                    + "|(?<STRING>" + STRING_PATTERN + ")"
                    + "|(?<COMMENT>" + COMMENT_PATTERN + ")"
    );

    public SyntaxHighlightingEditorPane() {
        this.codeArea = new CodeArea();
        this.executorService = Executors.newSingleThreadExecutor();
        setupEditor();
    }

    private void setupEditor() {

        codeArea.setParagraphGraphicFactory(LineNumberFactory.get(codeArea));

        codeArea.getStyleClass().add("syntax-editor");

        // Allow SplitPane divider to resize this editor smoothly.
        setMinHeight(0);
        codeArea.setMinHeight(0);
        VBox.setVgrow(codeArea, Priority.ALWAYS);

        codeArea.setStyle(
                "-fx-font-family: 'Courier New';" +
                        "-fx-font-size: 14pt;" +
                        "-fx-padding: 8;" +
                        "-fx-control-inner-background: #f5f5f5;"
        );

        // 🔥 RichTextFX 0.11.2 way
        codeArea.multiPlainChanges()
                .successionEnds(java.time.Duration.ofMillis(300))
                .subscribe(ignore -> {
                    executorService.execute(this::computeHighlighting);
                });

        setSpacing(5);
        setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");
        getStyleClass().add("syntax-highlighting-editor-pane");
        getChildren().add(codeArea);
    }

    private void computeHighlighting() {
        String text = codeArea.getText();
        StyleSpans<Collection<String>> spans = computeSpans(text);

        Platform.runLater(() -> codeArea.setStyleSpans(0, spans));
    }

    private static StyleSpans<Collection<String>> computeSpans(String text) {

        Matcher matcher = PATTERN.matcher(text);

        int lastEnd = 0;

        StyleSpansBuilder<Collection<String>> spans =
                new StyleSpansBuilder<>();

        while (matcher.find()) {

            String styleClass =
                    matcher.group("KEYWORD") != null ? "keyword" :
                            matcher.group("OPERATOR") != null ? "operator" :
                                    matcher.group("DELIMITER") != null ? "delimiter" :
                                            matcher.group("NUMBER") != null ? "number" :
                                                    matcher.group("STRING") != null ? "string" :
                                                            matcher.group("COMMENT") != null ? "comment" :
                                                                    null;

            spans.add(Collections.emptyList(), matcher.start() - lastEnd);
            spans.add(styleClass == null
                            ? Collections.emptyList()
                            : Collections.singleton(styleClass),
                    matcher.end() - matcher.start());

            lastEnd = matcher.end();
        }

        spans.add(Collections.emptyList(), text.length() - lastEnd);

        return spans.create();
    }

    public String getText() {
        return codeArea.getText();
    }

    public void setText(String text) {
        codeArea.replaceText(text);
    }

    public void clear() {
        codeArea.clear();
    }

    public CodeArea getCodeArea() {
        return codeArea;
    }

    public void shutdown() {
        executorService.shutdown();
    }
}