package controller.Dashboard;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class DashboardPageController {

    @FXML
    private Label activeRepairsLabel;

    @FXML
    private TableColumn<?, ?> customerColumn;

    @FXML
    private TableColumn<?, ?> dateColumn;

    @FXML
    private TableColumn<?, ?> deviceColumn;

    @FXML
    private Label lowStockCountLabel;

    @FXML
    private Label readyCollectionLabel;

    @FXML
    private TableView<?> recentRepairsTable;

    @FXML
    private TableColumn<?, ?> repairIdColumn;

    @FXML
    private TableColumn<?, ?> statusColumn;

    @FXML
    private Label todayRevenueLabel;

    @FXML
    private Label totalCustomersLabel;

}
