package com.example.trabsemestrallpc.ui;

import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;

/**
 * Simple editor pane for Mini Pascal code.
 */
public class EditorPane extends VBox {
    private final TextArea textArea;

    public EditorPane() {
        this.textArea = new TextArea();
        setupEditor();
    }

    private void setupEditor() {
        textArea.setWrapText(false);
        textArea.setStyle(
            "-fx-font-family: 'Courier New'; " +
            "-fx-font-size: 14pt; " +
            "-fx-padding: 8; " +
            "-fx-control-inner-background: #f5f5f5; " +
            "-fx-text-fill: #333333;"
        );
        textArea.setPrefRowCount(20);
        textArea.setScrollTop(0);

        setSpacing(5);
        setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");
        getStyleClass().add("editor-pane");
        getChildren().add(textArea);
    }

    public String getText() {
        return textArea.getText();
    }

    public void setText(String text) {
        textArea.setText(text);
    }

    public void clear() {
        textArea.clear();
    }

    public TextArea getTextArea() {
        return textArea;
    }
}
