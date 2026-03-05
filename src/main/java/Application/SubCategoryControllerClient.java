package Application;

import Entite.SubCategory;
import Services.ServiceSubCategory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class SubCategoryControllerClient implements Initializable {
    @FXML private TableView<SubCategory> tableView;
    @FXML private TableColumn<SubCategory, Long> idCol;
    @FXML private TableColumn<SubCategory, String> nameCol;
    @FXML private TableColumn<SubCategory, String> categoryCol;
    @FXML private Label messageLabel;

    private final ServiceSubCategory serviceSubCategory = new ServiceSubCategory();
    private final ObservableList<SubCategory> subCategoriesList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        categoryCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue() != null && cellData.getValue().getCategory() != null ? cellData.getValue().getCategory().getName() : ""));
        tableView.setItems(subCategoriesList);
        loadSubCategories();
    }

    private void loadSubCategories() {
        try {
            subCategoriesList.clear();
            subCategoriesList.addAll(serviceSubCategory.afficher());
        } catch (SQLException e) {
            messageLabel.setText("Erreur: " + e.getMessage());
            messageLabel.getStyleClass().setAll("error-label");
        }
    }
}
