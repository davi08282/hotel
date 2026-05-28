package com.davi.hotel.services;

import com.davi.hotel.model.Quartos;
import com.davi.hotel.model.Reservas;

import java.time.temporal.ChronoUnit;

public class ReservaService {

    // CALCULAR VALOR TOTAL
    public double calcularValorTotal(Reservas reserva) {

        long dias = ChronoUnit.DAYS.between(
                reserva.getCheckIn(),
                reserva.getCheckOut()
        );

        return dias * reserva.getQuarto().getDiaria();
    }

    // CHECK-IN
    public void fazerCheckIn(Quartos quarto) {

        quarto.setStatus("Ocupado");
    }

    // CHECK-OUT
    public void fazerCheckOut(Quartos quarto) {

        quarto.setStatus("Disponível");
    }
}
