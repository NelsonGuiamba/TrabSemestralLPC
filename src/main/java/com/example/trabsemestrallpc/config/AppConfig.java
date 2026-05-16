package com.example.trabsemestrallpc.config;

/**
 * Configuration settings for the Mini Pascal Lexical Analyzer.
 */
public class AppConfig {
    private String aiProvider; // "none", "openai", "anthropic", "gemini"
    private String apiToken;
    private String aiModel;
    private boolean aiEnabled;

    public AppConfig() {
        this.aiProvider = "none";
        this.apiToken = "";
        this.aiModel = "";
        this.aiEnabled = false;
    }

    public String getAiProvider() {
        return aiProvider;
    }

    public void setAiProvider(String aiProvider) {
        this.aiProvider = aiProvider;
    }

    public String getApiToken() {
        return apiToken;
    }

    public void setApiToken(String apiToken) {
        this.apiToken = apiToken;
    }

    public String getAiModel() {
        return aiModel;
    }

    public void setAiModel(String aiModel) {
        this.aiModel = aiModel;
    }

    public boolean isAiEnabled() {
        return aiEnabled && !aiProvider.equals("none") && !apiToken.isEmpty();
    }

    public void setAiEnabled(boolean aiEnabled) {
        this.aiEnabled = aiEnabled;
    }
}
