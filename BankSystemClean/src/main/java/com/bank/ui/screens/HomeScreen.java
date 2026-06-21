package com.bank.ui.screens;

import com.bank.ui.components.AlertHelper;
import com.bank.ui.components.SceneHelper;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomeScreen {

    private Stage stage;
    private Scene scene;

    public HomeScreen(Stage stage) {
        this.stage = stage;
        buildUI();
    }

    private void buildUI() {
        // Title
        Label mainTitle = new Label("Bank System");
        mainTitle.setId("title");

        // Buttons
        Button btnShow = new Button("Show All Accounts");
        Button btnInsert = new Button("Insert Account");
        Button btnDelete = new Button("Delete Account");
        Button btnSearch = new Button("Search Account");
        Button btnDeposit = new Button("Deposit");
        Button btnWithdraw = new Button("Withdraw");
        Button btnExit = new Button("Exit");
        btnExit.setId("exitbtn");

        // Set preferred sizes
        btnShow.setPrefSize(200, 50);
        btnInsert.setPrefSize(200, 50);
        btnDelete.setPrefSize(200, 50);
        btnSearch.setPrefSize(200, 50);
        btnDeposit.setPrefSize(200, 50);
        btnWithdraw.setPrefSize(200, 50);
        btnExit.setPrefSize(300, 50);

        // Layout Setup
        VBox left = new VBox(btnShow, btnSearch, btnInsert);
        left.setSpacing(40);

        VBox right = new VBox(btnDeposit, btnWithdraw, btnDelete);
        right.setSpacing(40);

        HBox middle = new HBox(left, right);
        middle.setSpacing(40);
        middle.setAlignment(Pos.CENTER);

        HBox bottom = new HBox(btnExit);
        bottom.setAlignment(Pos.CENTER);

        VBox root = new VBox(mainTitle, middle, bottom);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setSpacing(40);

        // Event Handlers
        btnExit.setOnAction(e -> {
            if (AlertHelper.showConfirmation("Are you sure you want to exit?")) {
                stage.close();
            }
        });

        btnShow.setOnAction(e -> {
            ShowAllAccountsScreen screen = new ShowAllAccountsScreen(stage);
            stage.setScene(screen.getScene());
        });

        btnInsert.setOnAction(e -> {
            InsertAccountScreen screen = new InsertAccountScreen(stage);
            stage.setScene(screen.getScene());
        });

        btnShow.setOnAction(e -> stage.setScene(new ShowAllAccountsScreen(stage).getScene()));

        btnInsert.setOnAction(e -> stage.setScene(new InsertAccountScreen(stage).getScene()));

        btnDelete.setOnAction(e -> stage.setScene(new DeleteAccountScreen(stage).getScene()));

        btnSearch.setOnAction(e -> stage.setScene(new SearchAccountScreen(stage).getScene()));

        btnDeposit.setOnAction(e -> stage.setScene(new DepositScreen(stage).getScene()));

        btnWithdraw.setOnAction(e -> stage.setScene(new WithdrawScreen(stage).getScene()));
        scene = new Scene(root, 600, 600);
        SceneHelper.applyCSS(scene);
    }

    public Scene getScene() {
        return scene;
    }
}