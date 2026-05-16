module com.example.trabsemestrallpc {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.fxmisc.richtext;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires okhttp3;
    requires reactfx;


    // Note: Jackson and OkHttp are automatic modules, don't require them here
    // They will be available on the module path

    opens com.example.trabsemestrallpc to javafx.fxml;
    opens com.example.trabsemestrallpc.ui to javafx.fxml;
    opens com.example.trabsemestrallpc.config;

    exports com.example.trabsemestrallpc;
    exports com.example.trabsemestrallpc.app;
    exports com.example.trabsemestrallpc.ui;
    exports com.example.trabsemestrallpc.lexer;
    exports com.example.trabsemestrallpc.ai;
    exports com.example.trabsemestrallpc.file;
    exports com.example.trabsemestrallpc.config;
    
}