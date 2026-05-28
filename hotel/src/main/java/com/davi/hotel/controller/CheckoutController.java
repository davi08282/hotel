package com.davi.hotel.controller;

import com.davi.hotel.dao.QuartoDAOImpl;
import com.davi.hotel.dao.ReservaDAOImpl;

import com.davi.hotel.model.Quartos;
import com.davi.hotel.model.Reservas;

import com.davi.hotel.services.ReservaService;

import javafx.fxml.FXML;

import javafx.scene.control.TextField;

import java.time.LocalDate;

public class CheckoutController {

    @FXML
    private TextField txtReservaId;

    private final ReservaDAOImpl reservaDAO =
            new ReservaDAOImpl();

    private final QuartoDAOImpl quartoDAO =
            new QuartoDAOImpl();

    private final ReservaService service =
            new ReservaService();

    public void realizarCheckOut() {

        try {

            int reservaId =
                    Integer.parseInt(
                            txtReservaId.getText()
                    );

            Reservas reserva =
                    reservaDAO.buscarPorId(reservaId);

            reserva.setCheckOut(
                    LocalDate.now()
            );

            double total =
                    service.calcularValorTotal(reserva);

            reserva.setValorTotal(total);

            reservaDAO.atualizar(reserva);

            Quartos quarto =
                    quartoDAO.buscarPorId(
                            reserva.getQuarto().getId()
                    );

            service.fazerCheckOut(quarto);

            quartoDAO.atualizar(quarto);

            System.out.println(
                    "Check-Out realizado!"
            );

            System.out.println(
                    "Valor total: R$ " + total
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}