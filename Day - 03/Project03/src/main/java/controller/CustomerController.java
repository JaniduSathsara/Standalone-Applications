package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import model.CustomerModel;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CustomerController {

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnReload;

    @FXML
    private TableColumn<?, ?> tblCustomers;

    @FXML
    private TextField txtCity;

    @FXML
    private TextField txtID;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtSalary;

    @FXML
    void ReloadBtn(ActionEvent event) {
        try {
            Connection connection = DriverManager.getConnection( "jdbc:mysql://localhost:3306/thogakade","root", "1234");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery( "SELECT * FROM Customer");
            System.out.println(resultSet);

            ArrayList<CustomerModel> customerModelArrayList = new ArrayList <>();

            while (resultSet.next()){
                customerModelArrayList.add(
                        new CustomerModel(
                            resultSet.getString( 1),
                            resultSet.getString( 2),
                            resultSet.getString( 3),
                            resultSet.getDouble( 4)
                        )
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
//        System.out.println(connection);
    }

    public void initialize (URL url, ResourceBundle resourceBundle){

    }

    @FXML
    void addBtn(ActionEvent event) {

    }

}



