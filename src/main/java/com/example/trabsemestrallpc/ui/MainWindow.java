package com.example.trabsemestrallpc.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.example.trabsemestrallpc.lexer.Lexer;
import com.example.trabsemestrallpc.file.FileManager;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/**
 * Main application window for the Mini Pascal Lexical Analyzer.
 */
public class MainWindow {
    private Stage stage;
    private SyntaxHighlightingEditorPane editorPane;
    private TokenTableView tokenTableView;
    private ErrorPanel errorPanel;
    private Label statusLabel;
    private String currentFilePath;
    private boolean isDirty;
    private boolean ignoreTextChange;

    public void show(Stage primaryStage) {
        this.stage = primaryStage;
        this.currentFilePath = null;
        this.isDirty = false;
        this.ignoreTextChange = false;

        setupUI();

        Scene scene = new Scene(buildRoot(), 1000, 800);
        java.net.URL cssUrl = getClass().getResource("/styles.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
        stage.setScene(scene);
        stage.setTitle("Mini Pascal Lexical Analyzer");
        stage.show();
    }

    private void setupUI() {
        stage.setOnCloseRequest(e -> {
            if (editorPane != null) {
                editorPane.shutdown();
            }
            System.exit(0);
        });
    }

    private BorderPane buildRoot() {
        BorderPane root = new BorderPane();

        // Menu bar
        root.setTop(createMenuBar());

        // Main content
        root.setCenter(createMainContent());

        // Status bar
        root.setBottom(createStatusBar());

        return root;
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        // File menu
        Menu fileMenu = new Menu("Arquivo");
        MenuItem newItem = new MenuItem("Novo");
        newItem.setAccelerator(new KeyCodeCombination(KeyCode.N, KeyCombination.CONTROL_DOWN));
        newItem.setOnAction(e -> handleNewFile());
        MenuItem openItem = new MenuItem("Abrir");
        openItem.setOnAction(e -> handleOpen());
        MenuItem saveItem = new MenuItem("Salvar");
        saveItem.setOnAction(e -> handleSave());
        MenuItem saveAsItem = new MenuItem("Salvar Como");
        saveAsItem.setOnAction(e -> handleSaveAs());
        MenuItem exitItem = new MenuItem("Sair");
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().addAll(newItem, openItem, saveItem, saveAsItem, new SeparatorMenuItem(), exitItem);

        // Edit menu
        Menu editMenu = new Menu("Editar");
        MenuItem undoItem = new MenuItem("Desfazer");
        undoItem.setOnAction(e -> editorPane.getCodeArea().undo());
        MenuItem redoItem = new MenuItem("Refazer");
        redoItem.setOnAction(e -> editorPane.getCodeArea().redo());
        MenuItem cutItem = new MenuItem("Cortar");
        cutItem.setOnAction(e -> editorPane.getCodeArea().cut());
        MenuItem copyItem = new MenuItem("Copiar");
        copyItem.setOnAction(e -> editorPane.getCodeArea().copy());
        MenuItem pasteItem = new MenuItem("Colar");
        pasteItem.setOnAction(e -> editorPane.getCodeArea().paste());
        editMenu.getItems().addAll(undoItem, redoItem, new SeparatorMenuItem(), 
                                    cutItem, copyItem, pasteItem);

        // Run menu
        Menu runMenu = new Menu("Executar");
        MenuItem analyzeItem = new MenuItem("Analisar Lexicamente");
        analyzeItem.setOnAction(e -> handleAnalyze());
        runMenu.getItems().add(analyzeItem);

        // Settings menu
        Menu settingsMenu = new Menu("Configurações");
        MenuItem configItem = new MenuItem("Preferências");
        configItem.setOnAction(e -> showSettings());
        settingsMenu.getItems().add(configItem);

        menuBar.getMenus().addAll(fileMenu, editMenu, runMenu, settingsMenu);
        return menuBar;
    }

    private VBox createMainContent() {
        VBox mainContent = new VBox();
        mainContent.setSpacing(0);
        mainContent.setPadding(new Insets(0));

        // Toolbar
        HBox toolbar = createToolbar();
        mainContent.getChildren().add(toolbar);

        // Editor pane
        editorPane = new SyntaxHighlightingEditorPane();
        editorPane.setMinHeight(0);
        editorPane.getCodeArea().textProperty().addListener((obs, oldValue, newValue) -> {
            if (!ignoreTextChange && !Objects.equals(oldValue, newValue)) {
                isDirty = true;
            }
        });

        // Token table with label
        tokenTableView = new TokenTableView();
        VBox tokenPane = new VBox(5);
        tokenPane.setPadding(new Insets(8));
        Label tokenLabel = new Label("Tokens:");
        tokenLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");
        tokenPane.getChildren().addAll(tokenLabel, tokenTableView);
        VBox.setVgrow(tokenTableView, Priority.ALWAYS);

        // Error panel with label
        errorPanel = new ErrorPanel();
        VBox errorPane = new VBox(5);
        errorPane.setPadding(new Insets(8));
        Label errorLabel = new Label("Resultado da Análise:");
        errorLabel.setStyle("-fx-font-size: 12; -fx-font-weight: bold;");
        errorPane.getChildren().addAll(errorLabel, errorPanel);
        VBox.setVgrow(errorPanel, Priority.ALWAYS);

        // Split pane for tokens and errors (horizontal divider)
        SplitPane outputSplitPane = new SplitPane();
        outputSplitPane.setOrientation(javafx.geometry.Orientation.VERTICAL);
        outputSplitPane.getItems().addAll(tokenPane, errorPane);
        outputSplitPane.setDividerPosition(0, 0.5); // 50% split by default
        outputSplitPane.setPrefHeight(300);

        // Main split pane for editor and output (horizontal divider)
        SplitPane mainSplitPane = new SplitPane();
        mainSplitPane.setOrientation(javafx.geometry.Orientation.VERTICAL);
        mainSplitPane.getItems().addAll(editorPane, outputSplitPane);
        mainSplitPane.setDividerPosition(0, 0.6); // 60% editor, 40% output by default
        VBox.setVgrow(mainSplitPane, Priority.ALWAYS);

        mainContent.getChildren().addAll(mainSplitPane);
        return mainContent;
    }

    private HBox createToolbar() {
        HBox toolbar = new HBox();
        toolbar.setSpacing(8);
        toolbar.setPadding(new Insets(5));
        toolbar.setStyle("-fx-border-color: #dddddd; -fx-border-width: 0 0 1 0;");

        Button newBtn = new Button("Novo");
        newBtn.setOnAction(e -> handleNewFile());

        Button openBtn = new Button("Abrir");
        openBtn.setOnAction(e -> handleOpen());
        
        Button saveBtn = new Button("Salvar");
        saveBtn.setOnAction(e -> handleSave());
        
        Button analyzeBtn = new Button("Analisar");
        analyzeBtn.setStyle("-fx-font-size: 12; -fx-padding: 5 20 5 20;");
        analyzeBtn.setStyle("-fx-font-size: 12; -fx-padding: 5 20 5 20; -fx-font-weight: bold;");
        analyzeBtn.setOnAction(e -> handleAnalyze());

        toolbar.getChildren().addAll(newBtn, openBtn, saveBtn, new Separator(), analyzeBtn);
        return toolbar;
    }

    private HBox createStatusBar() {
        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(5));
        statusBar.setStyle("-fx-border-color: #dddddd; -fx-border-width: 1 0 0 0;");
        statusBar.getStyleClass().add("status-bar");

        statusLabel = new Label("Pronto");
        statusBar.getChildren().add(statusLabel);
        return statusBar;
    }

    private void handleNewFile() {
        if (!confirmProceedWithUnsavedChanges("Criar novo arquivo", "Você tem alterações não salvas.")) {
            return;
        }

        ignoreTextChange = true;
        try {
            editorPane.clear();
            currentFilePath = null;
            isDirty = false;
            tokenTableView.clear();
            errorPanel.clear();
            updateStatus("Novo arquivo");
        } finally {
            ignoreTextChange = false;
        }
    }

    private void handleOpen() {
        if (!confirmProceedWithUnsavedChanges("Abrir arquivo", "Você tem alterações não salvas.")) {
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Abrir arquivo Pascal");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Arquivos Pascal", "*.pas"),
            new FileChooser.ExtensionFilter("Arquivos de Texto", "*.txt"),
            new FileChooser.ExtensionFilter("Todos os arquivos", "*.*")
        );

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try {
                String content = FileManager.openFile(file.getAbsolutePath());
                ignoreTextChange = true;
                try {
                    editorPane.setText(content);
                    currentFilePath = file.getAbsolutePath();
                    isDirty = false;
                    tokenTableView.clear();
                    errorPanel.clear();
                    updateStatus("Aberto: " + file.getName());
                } finally {
                    ignoreTextChange = false;
                }
            } catch (IOException ex) {
                showError("Erro ao abrir arquivo: " + ex.getMessage());
            }
        }
    }

    private void handleSave() {
        if (currentFilePath == null) {
            handleSaveAs();
        } else {
            try {
                FileManager.saveFile(currentFilePath, editorPane.getText());
                isDirty = false;
                updateStatus("Salvo: " + new File(currentFilePath).getName());
            } catch (IOException ex) {
                showError("Erro ao salvar arquivo: " + ex.getMessage());
            }
        }
    }

    private void handleSaveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Salvar arquivo Pascal");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Arquivos Pascal", "*.pas"),
            new FileChooser.ExtensionFilter("Arquivos de Texto", "*.txt")
        );

        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try {
                FileManager.saveFile(file.getAbsolutePath(), editorPane.getText());
                currentFilePath = file.getAbsolutePath();
                isDirty = false;
                updateStatus("Salvo: " + file.getName());
            } catch (IOException ex) {
                showError("Erro ao salvar arquivo: " + ex.getMessage());
            }
        }
    }

    private boolean confirmProceedWithUnsavedChanges(String title, String header) {
        if (!isDirty) {
            return true;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText("Deseja salvar antes de continuar?");

        ButtonType salvar = new ButtonType("Salvar");
        ButtonType descartar = new ButtonType("Descartar");
        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(salvar, descartar, cancelar);

        var result = alert.showAndWait();
        if (result.isEmpty() || result.get() == cancelar) {
            return false;
        }
        if (result.get() == descartar) {
            return true;
        }

        // salvar
        String beforePath = currentFilePath;
        handleSave();
        // If it still has no path and was dirty, user likely cancelled Save As.
        if (beforePath == null && currentFilePath == null && isDirty) {
            return false;
        }
        return !isDirty;
    }

    private void handleAnalyze() {
        String code = editorPane.getText();
        if (code.trim().isEmpty()) {
            updateStatus("Nenhum código para analisar");
            return;
        }

        try {
            Lexer lexer = new Lexer(code);
            var tokens = lexer.tokenize();
            var errors = lexer.getErrors();

            tokenTableView.updateTokens(tokens);
            errorPanel.updateErrors(errors);

            updateStatus(String.format("Análise concluída: %d tokens, %d erros", 
                tokens.size() - 1, errors.size())); // -1 for EOF token
        } catch (Exception ex) {
            showError("Erro na análise: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void showSettings() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Configurações");
        alert.setHeaderText("Preferências");
        alert.setContentText("Funcionalidade de configurações em breve...");
        alert.showAndWait();
    }

    private void updateStatus(String message) {
        statusLabel.setText(message);
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
