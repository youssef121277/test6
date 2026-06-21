package com.bank.ui.components;

import com.bank.model.Account;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * Reusable TableView for displaying Accounts
 */
public class AccountTableView extends TableView<Account> {

    public AccountTableView() {
        // Column 1: ID
        TableColumn<Account, String> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getId()));

        // Column 2: Name
        TableColumn<Account, String> colName = new TableColumn<>("Name");
        colName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));

        // Column 3: Balance
        TableColumn<Account, Double> colBalance = new TableColumn<>("Balance");
        colBalance.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getBalance()));

        // Column 4: Type
        TableColumn<Account, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getType()));

        // Add columns to the table
        this.getColumns().addAll(colId, colName, colBalance, colType);
        
        // Make columns resize automatically
        this.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }
}