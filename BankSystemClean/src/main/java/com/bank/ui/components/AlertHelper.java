package com.bank.ui.components;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

/**
 * Helper class to manage all UI Alerts centrally
 */
public class AlertHelper {

    public static void showError(String message) {
        new Alert(Alert.AlertType.ERROR, message).show();
    }

    public static void showSuccess(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).show();
    }

    public static void showWarning(String message) {
        new Alert(Alert.AlertType.WARNING, message).show();
    }

    public static void showInfo(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).show();
    }

    public static boolean showConfirmation(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, message);
        alert.setHeaderText("Please Confirm");
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }
}