package com.example.trabsemestrallpc.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import com.example.trabsemestrallpc.lexer.Token;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Displays tokens in a table format with scroll support.
 */
public class TokenTableView extends VBox {
    private final TableView<TokenRow> table;
    private final ScrollPane scrollPane;

    public TokenTableView() {
        this.table = new TableView<>();
        this.scrollPane = new ScrollPane(table);
        setupTable();
        setSpacing(8);
        setPadding(new Insets(8));
        getChildren().add(scrollPane);
        setStyle("-fx-border-color: #cccccc; -fx-border-width: 1;");
        getStyleClass().add("token-table");
        scrollPane.getStyleClass().add("scroll-pane");
    }

    private void setupTable() {
        table.setPrefHeight(300);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setStyle("-fx-font-size: 14pt;");

        // Lexeme column
        TableColumn<TokenRow, String> lexemeCol = new TableColumn<>("Lexema");
        lexemeCol.setCellValueFactory(new PropertyValueFactory<>("lexeme"));
        lexemeCol.setPrefWidth(150);

        // Type column
        TableColumn<TokenRow, String> typeCol = new TableColumn<>("Tipo");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(120);

        // Line column
        TableColumn<TokenRow, Integer> lineCol = new TableColumn<>("Linha");
        lineCol.setCellValueFactory(new PropertyValueFactory<>("line"));
        lineCol.setPrefWidth(80);

        // Column column
        TableColumn<TokenRow, Integer> columnCol = new TableColumn<>("Coluna");
        columnCol.setCellValueFactory(new PropertyValueFactory<>("column"));
        columnCol.setPrefWidth(80);

        table.getColumns().addAll(lexemeCol, typeCol, lineCol, columnCol);
        
        // Scroll pane configuration
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setStyle("-fx-padding: 0; -fx-control-inner-background: white;");
    }

    /**
     * Updates the table with tokens.
     *
     * @param tokens List of tokens to display
     */
    public void updateTokens(java.util.List<Token> tokens) {
        table.getItems().clear();
        for (Token token : tokens) {
            if (token.getType().toString().equals("EOF")) {
                continue; // Don't display EOF token
            }
            table.getItems().add(new TokenRow(token));
        }
    }

    /**
     * Clears all tokens from the table.
     */
    public void clear() {
        table.getItems().clear();
    }

    /**
     * Inner class representing a row in the token table.
     */
    public static class TokenRow {
        private final SimpleStringProperty lexeme;
        private final SimpleStringProperty type;
        private final SimpleIntegerProperty line;
        private final SimpleIntegerProperty column;

        public TokenRow(Token token) {
            this.lexeme = new SimpleStringProperty(token.getLexeme());
            this.type = new SimpleStringProperty(token.getType().toString());
            this.line = new SimpleIntegerProperty(token.getLine());
            this.column = new SimpleIntegerProperty(token.getColumn());
        }

        public String getLexeme() {
            return lexeme.get();
        }

        public String getType() {
            return type.get();
        }

        public int getLine() {
            return line.get();
        }

        public int getColumn() {
            return column.get();
        }
    }
}
