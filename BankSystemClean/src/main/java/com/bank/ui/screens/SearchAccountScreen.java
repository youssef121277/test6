package com.bank.ui.screens;

import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.ui.components.AccountTableView;
import com.bank.ui.components.AlertHelper;
import com.bank.ui.components.SceneHelper;
import com.bank.validation.Validation;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SearchAccountScreen {

    private Stage stage;
    private Scene scene;
    private BankService bankService;

    public SearchAccountScreen(Stage stage) {
        this.stage = stage;
        this.bankService = new BankService();
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("Search Account");
        title.setId("title");

        Label idLabel = new Label("Enter ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter Account ID");

        Button searchBtn = new Button("Search");
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(new HomeScreen(stage).getScene()));

        AccountTableView table = new AccountTableView();
        table.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);

        searchBtn.setOnAction(e -> {
            if (!Validation.isValidId(idField.getText())) {
                AlertHelper.showError("Please enter a valid ID");
                return;
            }
            try {
                Account acc = bankService.searchAccount(idField.getText().trim());
                if (acc != null) {
                    table.setItems(FXCollections.observableArrayList(acc));
                } else {
                    AlertHelper.showInfo("No account found with this ID");
                    table.getItems().clear();
                }
            } catch (Exception ex) {
                AlertHelper.showError("Search failed: " + ex.getMessage());
            }
        });

        GridPane grid = new GridPane();
        grid.add(idLabel, 0, 0);
        grid.add(idField, 1, 0);
        grid.add(searchBtn, 0, 1, 2, 1);
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        VBox root = new VBox(title, grid, table, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        scene = new Scene(root, 700, 500);
        SceneHelper.applyCSS(scene);
    }

    public Scene getScene() {
        return scene;
    }
}