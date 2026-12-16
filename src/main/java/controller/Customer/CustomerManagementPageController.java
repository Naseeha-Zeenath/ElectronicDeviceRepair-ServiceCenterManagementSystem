package controller.Customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CustomerManagementPageController {

    @FXML
    private TableColumn<?, ?> actionsColumn;

    @FXML
    private Label activeCustomersLabel;

    @FXML
    private Button addCustomerButton;

    @FXML
    private TextArea addressArea;

    @FXML
    private TableColumn<?, ?> addressColumn;

    @FXML
    private Button clearButton;

    @FXML
    private Label customerCountLabel;

    @FXML
    private TableColumn<?, ?> customerIdColumn;

    @FXML
    private TextField customerIdField;

    @FXML
    private TableView<?> customerTable;

    @FXML
    private Button deleteCustomerButton;

    @FXML
    private TableColumn<?, ?> emailColumn;

    @FXML
    private TextField emailField;

    @FXML
    private TableColumn<?, ?> fullNameColumn;

    @FXML
    private TextField fullNameField;

    @FXML
    private Label inactiveCustomersLabel;

    @FXML
    private TableColumn<?, ?> phoneColumn;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField searchField;

    @FXML
    private Label totalCustomersLabel;

    @FXML
    private Button updateCustomerButton;

    @FXML
    void addCustomer(ActionEvent event) {

    }

    @FXML
    void clearFields(ActionEvent event) {

    }

    @FXML
    void deleteCustomer(ActionEvent event) {

    }

    @FXML
    void searchCustomer(ActionEvent event) {

    }

    @FXML
    void updateCustomer(ActionEvent event) {

    }

}
