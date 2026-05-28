package com.davi.hotel.controller;

import com.davi.hotel.dao.QuartoDAOImpl;
import com.davi.hotel.dao.ReservaDAOImpl;

import com.davi.hotel.model.Quartos;
import com.davi.hotel.model.Reservas;

import com.davi.hotel.services.ReservaService;

import javafx.fxml.FXML;

import javafx.scene.control.TextField;

public class CheckInController {

    @FXML
    private TextField txtReservaId;

    private final ReservaDAOImpl reservaDAO =
            new ReservaDAOImpl();

    private final QuartoDAOImpl quartoDAO =
            new QuartoDAOImpl();

    private final ReservaService service =
            new ReservaService();

    public void realizarCheckIn() {

        try {

            int reservaId =
                    Integer.parseInt(
                            txtReservaId.getText()
                    );

            Reservas reserva =
                    reservaDAO.buscarPorId(reservaId);

            Quartos quarto =
                    quartoDAO.buscarPorId(
                            reserva.getQuarto().getId()
                    );

            service.fazerCheckIn(quarto);

            quartoDAO.atualizar(quarto);

            System.out.println("Check-In realizado!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}