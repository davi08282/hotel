package com.davi.hotel.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtSenha;

    @FXML
    public void entrar() {

        try {

            String usuario = txtUsuario.getText();

            String senha = txtSenha.getText();

            // LOGIN SIMPLES
            if (usuario.equals("admin") && senha.equals("123")) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Login");

                alert.setHeaderText(null);

                alert.setContentText("Login realizado com sucesso!");

                alert.showAndWait();

                System.out.println("Login realizado!");

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);

                alert.setTitle("Erro");

                alert.setHeaderText(null);

                alert.setContentText("Usuário ou senha inválidos!");

                alert.showAndWait();

                System.out.println("Erro no login!");
            }

        } catch (Exception e) {

            System.out.println("Erro no sistema!");

            e.printStackTrace();
        }
    }
}