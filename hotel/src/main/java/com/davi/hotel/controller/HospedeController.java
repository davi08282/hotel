package com.davi.hotel.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class HospedeController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtCpf;

    @FXML
    public void salvar() {

        String nome = txtNome.getText();

        String cpf = txtCpf.getText();

        System.out.println("Nome: " + nome);

        System.out.println("CPF: " + cpf);
    }
}