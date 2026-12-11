package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import module.Customer;

import java.awt.*;

public class SampleController {
    public PasswordField txtPassword;
    public TextField tctUserName;

    public void btnLogin(ActionEvent actionEvent) {
        System.out.println("hi");
    }

//    public TextField txtUserName;
//    public TextField txtUID;
//    public TextField txtUAge;
//    public TextField txtUPhone;
//
//    public void btnSubmits(ActionEvent actionEvent) {
//        Customer customer =  new Customer(
//            txtUserName.getText(),
//            txtUID.getText(),
//            txtUAge.getText(),
//            txtUPhone.getText()
//        );
//        System.out.println(customer.toString());
//    }
}


