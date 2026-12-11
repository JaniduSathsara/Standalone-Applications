package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import model.Customer;


public class homePageController {

    @FXML
    private Button btnAddCusomer;

    @FXML
    private TableColumn<?, ?> clmCity;

    @FXML
    private TableColumn<?, ?> clmName;

    @FXML
    private AnchorPane idHomePage;

    @FXML
    private TableView<Customer> tblCustomerList;

    @FXML
    private TextField txtCustomerCity;

    @FXML
    private TextField txtCustomerName;

    ObservableList<Customer> customers = FXCollections.observableArrayList();
    @FXML
    void addCustomerAction(ActionEvent event) {
        String cusName = txtCustomerName.getText();
        String cusCity = txtCustomerCity.getText();

        new Customer(cusName,cusCity);
        Customer customer = (new Customer(cusName,cusCity));
        customers.add(customer);
        System.out.println(customers);
        loadTable();
    }

    public void loadTable(){
        clmName.setCellValueFactory(new PropertyValueFactory<>( "customerName"));
        clmCity.setCellValueFactory(new PropertyValueFactory<>( "customerCity"));
        tblCustomerList.setItems(customers);

    }

}
