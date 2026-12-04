package com.example.passmanager;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CreateVaultController {

    @FXML
    private Button createButton;
    @FXML
    private CheckBox ackBox;
    @FXML
    private Label ackLabel;
    @FXML
    private TextField masterPassField;

//acknowledge label not shown at start
    @FXML
    public void initialize() {
        ackLabel.setVisible(false);

        ackBox.selectedProperty().addListener((obs, oldVal, isChecked) -> {
            if (isChecked) ackLabel.setVisible(false);
        });
    }
//warnings cant continue if not done
    @FXML
    private void onCreateClick() {
        String password = masterPassField.getText();

        if (!ackBox.isSelected()) {
            showError("You must check the box to continue.");
            return;
        }
        if (password.length() < 12) {
            showError("Master password must be at least 12 characters.");
            return;
        }

        try {
            Authentication.createMasterPassword(password);
        } catch (Exception e) {
            showError("Could not save the vault. Please try again.");
            return;
        }

        PasswordManagerApp.showVault();
    }

    private void showError(String message) {
        ackLabel.setText(message);
        ackLabel.setVisible(true);
    }


}


