package Application;

import Services.ServiceUser;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DashboardControllerFXML implements Initializable {

    @FXML private Label totalUsersLabel;
    @FXML private Label clientsLabel;
    @FXML private Label adminsLabel;
    @FXML private Label newThisMonthLabel;
    @FXML private Label activeTodayLabel;

    private final ServiceUser serviceUser = new ServiceUser();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadDashboard();
    }

    /** Recharge les indicateurs du tableau de bord (appelé à l’affichage ou au rafraîchissement). */
    public void refresh() {
        loadDashboard();
    }

    private void loadDashboard() {
        try {
            totalUsersLabel.setText(String.valueOf(serviceUser.getTotalUsers()));
            clientsLabel.setText(String.valueOf(serviceUser.getCountByRole("CLIENT")));
            int admins = serviceUser.getCountByRole("ADMIN") + serviceUser.getCountByRole("MANAGER");
            adminsLabel.setText(String.valueOf(admins));
            newThisMonthLabel.setText(String.valueOf(serviceUser.getNewInscritsThisMonth()));
            activeTodayLabel.setText(String.valueOf(serviceUser.getActiveToday()));
        } catch (SQLException e) {
            totalUsersLabel.setText("-");
            clientsLabel.setText("-");
            adminsLabel.setText("-");
            newThisMonthLabel.setText("-");
            activeTodayLabel.setText("-");
        }
    }
}
