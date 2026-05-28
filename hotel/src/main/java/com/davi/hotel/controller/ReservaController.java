package com.davi.hotel.controller;

import com.davi.hotel.dao.HospedeDAOImpl;
import com.davi.hotel.dao.QuartoDAOImpl;
import com.davi.hotel.dao.ReservaDAOImpl;

import com.davi.hotel.model.Hospedes;
import com.davi.hotel.model.Quartos;
import com.davi.hotel.model.Reservas;

import com.davi.hotel.services.ReservaService;

import javafx.fxml.FXML;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class ReservaController {

    @FXML
    private TextField txtHospedeId;

    @FXML
    private TextField txtQuartoId;

    @FXML
    private DatePicker dpCheckIn;

    @FXML
    private DatePicker dpCheckOut;

    private final HospedeDAOImpl hospedeDAO =
            new HospedeDAOImpl();

    private final QuartoDAOImpl quartoDAO =
            new QuartoDAOImpl();

    private final ReservaDAOImpl reservaDAO =
            new ReservaDAOImpl();

    private final ReservaService service =
            new ReservaService();

    public void fazerReserva() {

        try {

            int hospedeId =
                    Integer.parseInt(
                            txtHospedeId.getText()
                    );

            int quartoId =
                    Integer.parseInt(
                            txtQuartoId.getText()
                    );

            Hospedes hospede =
                    hospedeDAO.buscarPorId(hospedeId);

            Quartos quarto =
                    quartoDAO.buscarPorId(quartoId);

            Reservas reserva = new Reservas();

            reserva.setHospede(hospede);

            reserva.setQuarto(quarto);

            reserva.setCheckIn(
                    dpCheckIn.getValue()
            );

            reserva.setCheckOut(
                    dpCheckOut.getValue()
            );

            double total =
                    service.calcularValorTotal(reserva);

            reserva.setValorTotal(total);

            reservaDAO.inserir(reserva);

            System.out.println("Reserva realizada!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void listarReservas() {

        reservaDAO.listar()
                .forEach(System.out::println);
    }
}