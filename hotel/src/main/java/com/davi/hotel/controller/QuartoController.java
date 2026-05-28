package com.davi.hotel.controller;

import com.davi.hotel.dao.QuartoDAOImpl;
import com.davi.hotel.model.Quartos;


import javafx.fxml.FXML;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class QuartoController {

    @FXML
    private TextField txtNumero;

    @FXML
    private ComboBox<String> cbTipo;

    @FXML
    private TextField txtDiaria;

    @FXML
    private ComboBox<String> cbStatus;

    @FXML
    public void initialize() {

        cbTipo.getItems().addAll(
                "Single",
                "Double",
                "Luxury"
        );

        cbStatus.getItems().addAll(
                "Disponível",
                "Ocupado"
        );
    }

    public void salvarQuarto() {

        Quartos quarto = new Quartos();

        quarto.setNumero(
                Integer.parseInt(
                        txtNumero.getText()
                )
        );

        quarto.setType(
                cbTipo.getValue()
        );

        quarto.setDaily_rate(
                Double.parseDouble(
                        txtDiaria.getText()
                )
        );

        quarto.setStatus(
                cbStatus.getValue()
        );

        QuartoDAOImpl dao =
                new QuartoDAOImpl();

        dao.inserir(quarto);

        System.out.println("Quarto salvo!");
    }
}