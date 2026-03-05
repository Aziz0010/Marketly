package Application;

import Entite.Provider;
import Services.ServiceProvider;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ProviderControllerFXML implements Initializable {
    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField addressField;
    @FXML private Button addButton;
    @FXML private Button updateButton;
    @FXML private Button deleteButton;
    @FXML private Button refreshButton;
    @FXML private TableView<Provider> tableView;
    @FXML private TableColumn<Provider, Long> idCol;
    @FXML private TableColumn<Provider, String> nameCol;
    @FXML private TableColumn<Provider, String> phoneCol;
    @FXML private TableColumn<Provider, String> addressCol;
    @FXML private Label messageLabel;

    private final ServiceProvider serviceProvider = new ServiceProvider();
    private final ObservableList<Provider> providersList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        tableView.setItems(providersList);
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            if (n != null) {
                idField.setText(String.valueOf(n.getId()));
                nameField.setText(n.getName());
                phoneField.setText(n.getPhone());
                addressField.setText(n.getAddress());
            }
        });
        loadProviders();
    }

    @FXML private void handleAdd() {
        try {
            if (nameField.getText().isEmpty()) { showMessage("Remplir le nom", "error"); return; }
            if (serviceProvider.ajouter(new Provider(null, nameField.getText(), phoneField.getText(), addressField.getText()))) {
                showMessage("Fournisseur ajouté!", "success"); clearFields(); loadProviders();
            }
        } catch (SQLException ex) { showMessage("Erreur: " + ex.getMessage(), "error"); }
    }

    @FXML private void handleUpdate() {
        try {
            if (idField.getText().isEmpty()) { showMessage("Sélectionnez un fournisseur", "error"); return; }
            if (serviceProvider.modifier(new Provider(Long.parseLong(idField.getText()), nameField.getText(), phoneField.getText(), addressField.getText()))) {
                showMessage("Fournisseur modifié!", "success"); clearFields(); loadProviders();
            }
        } catch (SQLException ex) { showMessage("Erreur: " + ex.getMessage(), "error"); }
    }

    @FXML private void handleDelete() {
        try {
            Provider p = tableView.getSelectionModel().getSelectedItem();
            if (p != null && new Alert(Alert.AlertType.CONFIRMATION, "Supprimer ce fournisseur?").showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                if (serviceProvider.supprimer(p)) { showMessage("Fournisseur supprimé!", "success"); clearFields(); loadProviders(); }
            }
        } catch (SQLException ex) { showMessage("Erreur: " + ex.getMessage(), "error"); }
    }

    @FXML private void handleRefresh() { loadProviders(); }

    private void loadProviders() {
        try { providersList.clear(); providersList.addAll(serviceProvider.afficher()); }
        catch (SQLException e) { showMessage("Erreur: " + e.getMessage(), "error"); }
    }
    private void clearFields() { idField.clear(); nameField.clear(); phoneField.clear(); addressField.clear(); }
    private void showMessage(String msg, String type) {
        messageLabel.setText(msg);
        messageLabel.getStyleClass().setAll("error".equals(type) ? "error-label" : "success-label");
    }
}
