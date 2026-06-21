package com.bank.ui.screens;

import com.bank.service.BankService;
import com.bank.ui.components.AlertHelper;
import com.bank.ui.components.SceneHelper;
import com.bank.validation.Validation;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DeleteAccountScreen {

    private Stage stage;
    private Scene scene;
    private BankService bankService;

    public DeleteAccountScreen(Stage stage) {
        this.stage = stage;
        this.bankService = new BankService();
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("Delete Account");
        title.setId("title");

        Label idLabel = new Label("Enter ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        Button deleteBtn = new Button("Delete");
        deleteBtn.setId("exitbtn");
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(new HomeScreen(stage).getScene()));

        deleteBtn.setOnAction(e -> {
            if (!Validation.isValidId(idField.getText())) {
                AlertHelper.showError("Please enter a valid ID");
                return;
            }
            if (AlertHelper.showConfirmation("Are you sure you want to delete this account?")) {
                try {
                    bankService.deleteAccount(idField.getText().trim());
                    AlertHelper.showSuccess("Account deleted successfully!");
                    idField.clear();
                } catch (Exception ex) {
                    AlertHelper.showError("Delete failed: " + ex.getMessage());
                }
            }
        });

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(deleteBtn, 0, 1, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(20);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        scene = new Scene(root, 500, 400);
        SceneHelper.applyCSS(scene);
    }

    public Scene getScene() {
        return scene;
    }
}