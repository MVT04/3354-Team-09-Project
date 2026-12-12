package team09.p3;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javafx.stage.FileChooser;

import javax.crypto.NoSuchPaddingException;
import java.nio.file.Path;
import java.io.File;
import java.io.IOException;

public class VaultController {

    @FXML
    private Button addButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button editButton;
    @FXML
    private Button generateButton;
    @FXML
    private Button restoreButton;
    @FXML
    private ToggleButton showCells;
    @FXML
    private TextField searchField;
    @FXML
    private TableView<PasswordEntry> entryTable;
    @FXML
    private TableColumn<PasswordEntry, String> siteColumn;
    @FXML
    private TableColumn<PasswordEntry, String> usernameColumn;
    @FXML
    private TableColumn<PasswordEntry, String> passwordColumn;


    private final ObservableList<PasswordEntry> entries = FXCollections.observableArrayList();

    //Table initalization
    @FXML
    public void initialize() {


        // Tell each column which getter to display
        siteColumn.setCellValueFactory(new PropertyValueFactory<>("site"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));

        //hiding all the cells for passwords
        passwordColumn.setCellFactory(column -> new TableCell<PasswordEntry, String>() {
            @Override
            protected void updateItem(String password, boolean empty) {
                super.updateItem(password, empty);
                if (empty || password == null) {
                    setText(null);
                } else if (showCells.isSelected()) {
                    setText(password);
                } else {
                    setText("••••••••••••••");
                }
            }
        });

        showCells.selectedProperty().addListener((obs, oldVal, newVal) -> {
            entryTable.refresh();
            showCells.setText(newVal ? "Hide Passwords" : "Show Passwords");
        });

        // Fake data for now
        entries.add(new PasswordEntry("netflix.com", "me@email.com", "pass123"));
        entries.add(new PasswordEntry("github.com", "myuser", "hunter2"));

        // Search filtering
        FilteredList<PasswordEntry> filtered = new FilteredList<>(entries, e -> true);
        searchField.textProperty().addListener((obs, oldText, newText) -> {
            String search = newText.toLowerCase();
            filtered.setPredicate(e ->
                    search.isEmpty()
                            || e.getSite().toLowerCase().contains(search)
                            || e.getUsername().toLowerCase().contains(search));
        });

        entryTable.setItems(filtered);
    }

    //Adding an entry
    @FXML

    private void onAddClick() {
        Dialog<PasswordEntry> dialog = new Dialog<>();
        dialog.setTitle("Add Entry");

        TextField siteField = new TextField();
        siteField.setPromptText("Site");

        TextField userField = new TextField();
        userField.setPromptText("Username");

        TextField passField = new TextField();
        passField.setPromptText("Password");

        Button generateButton = new Button("Generate Password");
        //generateButton.setOnAction(event -> passField.setText(generatePassword()));
        Label generatedLabel = new Label("Generated password applied.");
        generatedLabel.setWrapText(true);
        generatedLabel.setManaged(false);

        generateButton.setOnAction(event -> {
            GenerateController gc = new GenerateController();
            gc.asksForPassword();
            String generated = gc.getText();
            String getStrength = gc.getStrength();
            passField.setText(generated);
            generatedLabel.setText(getStrength);
            generatedLabel.setVisible(true);
            generatedLabel.setManaged(true);

            //to resize dialogue box after label beomes visible
            javafx.application.Platform.runLater(() -> {
                dialog.getDialogPane().layout();
                if (dialog.getDialogPane().getScene() != null &&
                        dialog.getDialogPane().getScene().getWindow() != null) {
                    dialog.getDialogPane().getScene().getWindow().sizeToScene();
                }
            });
        });


        HBox passwordRow = new HBox(8, passField, generateButton);
        passwordRow.setAlignment(Pos.CENTER_LEFT);

        VBox content = new VBox(10, siteField, userField, passwordRow, generatedLabel);
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        // Turn the OK click into a PasswordEntry (or null if cancelled)
        dialog.setResultConverter(button -> {
            if (button == ButtonType.OK) {
                return new PasswordEntry(
                        siteField.getText(),
                        userField.getText(),
                        passField.getText()
                );
            }
            return null;
        });

        dialog.showAndWait().ifPresent(entries::add);
    }

    private String generatePassword() {
        // uc01 password generator logic
        GenerateController gc = new GenerateController();
        gc.asksForPassword();
        //System.out.println(gc.getText());
        return gc.getText();
    }
//deleting a entry
    @FXML
    private void onRemoveClick() {
        PasswordEntry selected = entryTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            entries.remove(selected);
        }
    }
//editing an entry
    @FXML
    private void onEditClick(){
        PasswordEntry selected = entryTable.getSelectionModel().getSelectedItem();
        if(selected == null){
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Edit Entry");

        // Pre-fill the fields with the current values
        TextField siteField = new TextField(selected.getSite());
        TextField userField = new TextField(selected.getUsername());
        TextField passField = new TextField(selected.getPassword());

        dialog.getDialogPane().setContent(new VBox(10, siteField, userField, passField));
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.showAndWait().ifPresent(button -> {
            if (button == ButtonType.OK) {
                selected.setSite(siteField.getText());
                selected.setUsername(userField.getText());
                selected.setPassword(passField.getText());
                entryTable.refresh(); // redraw the rows with the new values
            }
        });

    }

    public void replaceEntries(List<PasswordEntry> restoredEntries) {
        entries.setAll(restoredEntries);
    }

    @FXML
    private void onRestoreClick() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Backup File");

        File selectedFile = fileChooser.showOpenDialog(
                entryTable.getScene().getWindow()
        );

        if (selectedFile == null) {
            return;
        }

        Alert confirm = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Restoring this backup will replace all current vault contents.",
                ButtonType.OK,
                ButtonType.CANCEL
        );

        confirm.setTitle("Restore Backup");
        confirm.setHeaderText("Replace current vault contents?");

        confirm.showAndWait().ifPresent(button -> {
            if (button == ButtonType.OK) {
                try {
                    BackupController backupController =
                            new BackupController(this);

                    backupController.restoreBackup(selectedFile.toPath());

                    new Alert(
                            Alert.AlertType.INFORMATION,
                            "Backup restored successfully."
                    ).showAndWait();

                } catch (IOException e) {
                    new Alert(
                            Alert.AlertType.ERROR,
                            "Could not restore backup: " + e.getMessage()
                    ).showAndWait();
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchPaddingException | NoSuchAlgorithmException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    public List<PasswordEntry> getEntries(){
        List<PasswordEntry> entriesList = (List<PasswordEntry>) entries;
        return entriesList;
    }
}
