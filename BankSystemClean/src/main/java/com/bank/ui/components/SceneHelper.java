package com.bank.ui.components;

import javafx.scene.Scene;

public class SceneHelper {
    
    public static void applyCSS(Scene scene) {
        String cssPath = SceneHelper.class.getResource("/ui/styles/css.css").toExternalForm();
        scene.getStylesheets().add(cssPath);
    }
}