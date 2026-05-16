package com.example.trabsemestrallpc.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.example.trabsemestrallpc.config.AppConfig;
import com.example.trabsemestrallpc.config.ConfigManager;

/**
 * Settings dialog for configuring AI providers and API tokens.
 */
public class SettingsDialog extends Stage {
    private final AppConfig config;
    private ComboBox<String> providerCombo;
    private PasswordField tokenField;
    private TextField modelField;
    private CheckBox enableAiCheckbox;

    public SettingsDialog(AppConfig config) {
        this.config = config;
        setupUI();
    }

    private void setupUI() {
        setTitle("Settings - Mini Pascal Lexer");
        setResizable(false);
        setWidth(500);
        setHeight(350);

        VBox root = new VBox();
        root.setSpacing(12);
        root.setPadding(new Insets(15));

        // AI Provider
        VBox providerBox = new VBox();
        providerBox.setSpacing(5);
        Label providerLabel = new Label("AI Provider:");
        providerLabel.setStyle("-fx-font-weight: bold;");
        providerCombo = new ComboBox<>();
        providerCombo.getItems().addAll("none", "openai", "anthropic", "gemini");
        providerCombo.setValue(config.getAiProvider());
        providerCombo.setPrefWidth(400);
        providerBox.getChildren().addAll(providerLabel, providerCombo);

        // API Token
        VBox tokenBox = new VBox();
        tokenBox.setSpacing(5);
        Label tokenLabel = new Label("API Token:");
        tokenLabel.setStyle("-fx-font-weight: bold;");
        tokenField = new PasswordField();
        tokenField.setText(config.getApiToken());
        tokenField.setPromptText("Enter your API token");
        tokenField.setPrefWidth(400);
        tokenBox.getChildren().addAll(tokenLabel, tokenField);

        // Model
        VBox modelBox = new VBox();
        modelBox.setSpacing(5);
        Label modelLabel = new Label("Model (optional):");
        modelLabel.setStyle("-fx-font-weight: bold;");
        modelField = new TextField();
        modelField.setText(config.getAiModel());
        modelField.setPromptText("e.g., gpt-3.5-turbo, claude-3-sonnet, gemini-2.5-flash");
        modelField.setPrefWidth(400);
        modelBox.getChildren().addAll(modelLabel, modelField);

        // Enable AI
        enableAiCheckbox = new CheckBox("Enable AI assistance");
        enableAiCheckbox.setSelected(config.isAiEnabled());

        // Button box
        HBox buttonBox = new HBox();
        buttonBox.setSpacing(10);
        buttonBox.setStyle("-fx-alignment: center-right;");
        
        Button testBtn = new Button("Test Connection");
        testBtn.setOnAction(e -> testConnection());
        
        Button saveBtn = new Button("Save");
        saveBtn.setStyle("-fx-font-size: 12;");
        saveBtn.setPrefWidth(80);
        saveBtn.setOnAction(e -> handleSave());
        
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setPrefWidth(80);
        cancelBtn.setOnAction(e -> close());
        
        buttonBox.getChildren().addAll(testBtn, new Separator(javafx.geometry.Orientation.VERTICAL), saveBtn, cancelBtn);

        root.getChildren().addAll(
            new Label("AI Configuration"),
            providerBox,
            tokenBox,
            modelBox,
            enableAiCheckbox,
            new Separator(),
            buttonBox
        );

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        setScene(new javafx.scene.Scene(scrollPane));
    }

    private void testConnection() {
        String provider = providerCombo.getValue();
        String token = tokenField.getText();

        if ("none".equals(provider) || token.isEmpty()) {
            showAlert("Invalid Configuration", "Please select a provider and enter an API token.");
            return;
        }

        showAlert("Connection Test", "Connection test feature coming soon...");
    }

    private void handleSave() {
        config.setAiProvider(providerCombo.getValue());
        config.setApiToken(tokenField.getText());
        config.setAiModel(modelField.getText());
        config.setAiEnabled(enableAiCheckbox.isSelected());
        
        ConfigManager.saveConfig(config);
        showAlert("Success", "Settings saved successfully!");
        close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
