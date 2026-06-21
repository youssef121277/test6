package com.bank.ui.screens;

import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.ui.components.AccountTableView;
import com.bank.ui.components.AlertHelper;
import com.bank.ui.components.SceneHelper;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class ShowAllAccountsScreen {

    private Stage stage;
    private Scene scene;
    private BankService bankService;

    public ShowAllAccountsScreen(Stage stage) {
        this.stage = stage;
        this.bankService = new BankService();
        buildUI();
    }

    private void buildUI() {
        Label title = new Label("All Accounts");
        title.setId("title");

        // استخدام الـ TableView الموحد
        AccountTableView table = new AccountTableView();
        table.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> stage.setScene(new HomeScreen(stage).getScene()));

        VBox root = new VBox(title, table, backBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setSpacing(20);

        scene = new Scene(root, 800, 600);
        SceneHelper.applyCSS(scene);
        loadAccounts(table);
    }

    private void loadAccounts(AccountTableView table) {
        try {
            List<Account> accounts = bankService.getAllAccounts();
            ObservableList<Account> observableList = FXCollections.observableArrayList(accounts);
            table.setItems(observableList);
        } catch (Exception e) {
            AlertHelper.showError("Failed to load accounts: " + e.getMessage());
        }
    }

    public Scene getScene() {
        return scene;
    }
}