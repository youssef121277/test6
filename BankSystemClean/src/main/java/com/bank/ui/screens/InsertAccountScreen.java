package com.bank.ui.screens;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingAccount;
import com.bank.service.BankService;
import com.bank.ui.components.AlertHelper;
import com.bank.ui.components.SceneHelper;
import com.bank.validation.Validation;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InsertAccountScreen {

    private Stage stage;
    private Scene scene;
    private BankService bankService;
    private RadioButton rbSaving;

    public InsertAccountScreen(Stage stage) {
        this.stage = stage;
        this.bankService = new BankService();
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("Insert New Account");
        title.setId("title");

        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter Account Name");

        TextField balanceField = new TextField();
        balanceField.setPromptText("Enter Initial Balance");

        ToggleGroup typeGroup = new ToggleGroup();
        rbSaving = new RadioButton("Saving Account");
        RadioButton rbCurrent = new RadioButton("Current Account");
        rbSaving.setToggleGroup(typeGroup);
        rbCurrent.setToggleGroup(typeGroup);
        rbSaving.setSelected(true);

        Button insertBtn = new Button("Insert");
        insertBtn.setId("ok-btn");

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(new HomeScreen(stage).getScene()));

        insertBtn.setOnAction(e -> handleInsert(idField, nameField, balanceField, typeGroup));

        GridPane grid = new GridPane();
        grid.add(new Label("ID:"), 0, 0);
        grid.add(idField, 1, 0);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Balance:"), 0, 2);
        grid.add(balanceField, 1, 2);
        grid.add(rbSaving, 0, 3);
        grid.add(rbCurrent, 1, 3);
        grid.add(insertBtn, 0, 4, 2, 1);

        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);

        scene = new Scene(root, 500, 500);
        SceneHelper.applyCSS(scene);
    }

    private void handleInsert(TextField idField, TextField nameField, TextField balanceField, ToggleGroup typeGroup) {
        if (!Validation.isValidId(idField.getText())) {
            AlertHelper.showError("Please enter a valid ID");
            return;
        }
        if (!Validation.isValidName(nameField.getText())) {
            AlertHelper.showError("Please enter a valid Name");
            return;
        }
        if (!Validation.isValidBalance(balanceField.getText())) {
            AlertHelper.showError("Balance must be a number >= 0");
            return;
        }
        if (typeGroup.getSelectedToggle() == null) {
            AlertHelper.showWarning("Please select account type");
            return;
        }

        if (!AlertHelper.showConfirmation("Are you sure you want to insert this account?")) {
            return;
        }

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        double balance = Double.parseDouble(balanceField.getText().trim());
        boolean isSaving = typeGroup.getSelectedToggle().equals(rbSaving);

        Account account;
        if (isSaving) {
            account = new SavingAccount(id, name, balance);
        } else {
            account = new CurrentAccount(id, name, balance);
        }

        try {
            bankService.insertAccount(account);
            AlertHelper.showSuccess("Account inserted successfully!");

            idField.clear();
            nameField.clear();
            balanceField.clear();
            typeGroup.selectToggle(rbSaving);
        } catch (Exception ex) {
            AlertHelper.showError("Insert failed: " + ex.getMessage());
        }
    }

    public Scene getScene() {
        return scene;
    }
}