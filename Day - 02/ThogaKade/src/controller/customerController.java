package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;

public class customerController {
    public TextField txtUserName;
    public PasswordField txtPassword;

    public void checkLogins(){
        String userName = txtUserName.getText();
        String password = txtPassword.getText();

        if(userName.equals("admin") && password .equals("admin00")){
            System.out.println("hi");
        }else{
            System.out.println("wrong password");
        }
    }
    public void btnLoginAction(ActionEvent actionEvent) {
        checkLogins();


    }
}
