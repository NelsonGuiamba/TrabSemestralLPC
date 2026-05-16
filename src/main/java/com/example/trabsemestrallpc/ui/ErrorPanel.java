package com.example.trabsemestrallpc.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import com.example.trabsemestrallpc.lexer.LexicalError;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Displays lexical errors in a table format with scroll support.
 */
public class ErrorPanel extends VBox {
    private final Label titleLabel;
    private final TableView<ErrorRow> errorTable;
    private final ScrollPane scrollPane;

    public ErrorPanel() {
        this.titleLabel = new Label("Erros Léxicos");
        this.errorTable = new TableView<>();
        this.scrollPane = new ScrollPane(errorTable);
        
        setupUI();
        getStyleClass().add("error-panel");
    }

    private void setupUI() {
        setSpacing(8);
        setPadding(new Insets(8));
        setStyle("-fx-border-color: #ffcccc; -fx-border-width: 1; -fx-background-color: #fff5f5;");

        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #cc0000;");

        setupTable();
        errorTable.setPrefHeight(200);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setStyle("-fx-padding: 0; -fx-control-inner-background: white;");

        getChildren().addAll(titleLabel, scrollPane);
    }

    private void setupTable() {
        errorTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        errorTable.setStyle("-fx-font-size: 14pt;");

        // Line column
        TableColumn<ErrorRow, Integer> lineCol = new TableColumn<>("Linha");
        lineCol.setCellValueFactory(new PropertyValueFactory<>("line"));
        lineCol.setPrefWidth(80);

        // Column column
        TableColumn<ErrorRow, Integer> columnCol = new TableColumn<>("Coluna");
        columnCol.setCellValueFactory(new PropertyValueFactory<>("column"));
        columnCol.setPrefWidth(80);

        // Message column
        TableColumn<ErrorRow, String> messageCol = new TableColumn<>("Mensagem");
        messageCol.setCellValueFactory(new PropertyValueFactory<>("message"));
        messageCol.setPrefWidth(400);

        // Token column
        TableColumn<ErrorRow, String> tokenCol = new TableColumn<>("Token");
        tokenCol.setCellValueFactory(new PropertyValueFactory<>("token"));
        tokenCol.setPrefWidth(100);

        errorTable.getColumns().addAll(lineCol, columnCol, messageCol, tokenCol);
    }

    /**
     * Updates the panel with errors.
     *
     * @param errors List of errors to display
     */
    public void updateErrors(java.util.List<LexicalError> errors) {
        errorTable.getItems().clear();
        
        if (errors.isEmpty()) {
            titleLabel.setText("✓ Nenhum erro léxico encontrado");
            titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #008000;");
            setStyle("-fx-border-color: #ccffcc; -fx-border-width: 1; -fx-background-color: #f5fff5;");
        } else {
            titleLabel.setText("✗ Foram encontrados " + errors.size() + " erro(s) léxicos");
            titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #cc0000;");
            setStyle("-fx-border-color: #ffcccc; -fx-border-width: 1; -fx-background-color: #fff5f5;");
            
            for (LexicalError error : errors) {
                errorTable.getItems().add(new ErrorRow(error));
            }
        }
    }

    /**
     * Clears all errors from the panel.
     */
    public void clear() {
        errorTable.getItems().clear();
        titleLabel.setText("Erros lexicos");
        titleLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold; -fx-text-fill: #cc0000;");
    }

    /**
     * Inner class representing a row in the error table.
     */
    public static class ErrorRow {
        private final SimpleIntegerProperty line;
        private final SimpleIntegerProperty column;
        private final SimpleStringProperty message;
        private final SimpleStringProperty token;

        public ErrorRow(LexicalError error) {
            this.line = new SimpleIntegerProperty(error.getLine());
            this.column = new SimpleIntegerProperty(error.getColumn());
            this.message = new SimpleStringProperty(error.getMessage());
            this.token = new SimpleStringProperty(error.getProblemToken());
        }

        public int getLine() {
            return line.get();
        }

        public int getColumn() {
            return column.get();
        }

        public String getMessage() {
            return message.get();
        }

        public String getToken() {
            return token.get();
        }
    }
}
