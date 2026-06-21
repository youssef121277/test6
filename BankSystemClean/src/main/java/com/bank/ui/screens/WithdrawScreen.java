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

public class WithdrawScreen {

    private Stage stage;
    private Scene scene;
    private BankService bankService;

    public WithdrawScreen(Stage stage) {
        this.stage = stage;
        this.bankService = new BankService();
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("Withdraw Money");
        title.setId("title");

        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter Amount");

        Button withdrawBtn = new Button("Withdraw");
        withdrawBtn.setId("exitbtn");
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(new HomeScreen(stage).getScene()));

        withdrawBtn.setOnAction(e -> {
            if (!Validation.isValidId(idField.getText()) || !Validation.isValidAmount(amountField.getText())) {
                AlertHelper.showError("Please fill all fields correctly");
                return;
            }
            try {
                String id = idField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());

                bankService.withdraw(id, amount);
                AlertHelper.showSuccess("Withdrawal successful!");
                amountField.clear();
            } catch (Exception ex) {
                AlertHelper.showError("Withdrawal failed: " + ex.getMessage());
            }
        });

        GridPane grid = new GridPane();
        grid.add(new Label("ID:"), 0, 0);
        grid.add(idField, 1, 0);
        grid.add(new Label("Amount:"), 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(withdrawBtn, 0, 2, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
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