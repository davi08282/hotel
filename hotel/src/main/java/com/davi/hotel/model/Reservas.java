package com.davi.hotel.model;

import java.time.LocalDate;

public class Reservas {

        private int id;
        private Hospedes hospede;
        private Quartos quarto;
        private LocalDate checkIn;
        private LocalDate checkOut;
        private double valorTotal;

        // CONSTRUTOR VAZIO
        public Reservas() {

        }

        // CONSTRUTOR COMPLETO
        public Reservas(int id,
                        Hospedes hospede,
                        Quartos quarto,
                        LocalDate checkIn,
                        LocalDate checkOut,
                        double valorTotal) {

            this.id = id;
            this.hospede = hospede;
            this.quarto = quarto;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            this.valorTotal = valorTotal;
        }

        // GET ID
        public int getId() {
            return id;
        }

        // SET ID
        public void setId(int id) {
            this.id = id;
        }

        // GET HOSPEDE
        public Hospedes getHospede() {
            return hospede;
        }

        // SET HOSPEDE
        public void setHospede(Hospedes hospede) {
            this.hospede = hospede;
        }

        // GET QUARTO
        public Quartos getQuarto() {
            return quarto;
        }

        // SET QUARTO
        public void setQuarto(Quartos quarto) {
            this.quarto = quarto;
        }

        // GET CHECK-IN
        public LocalDate getCheckIn() {
            return checkIn;
        }

        // SET CHECK-IN
        public void setCheckIn(LocalDate checkIn) {
            this.checkIn = checkIn;
        }

        // GET CHECK-OUT
        public LocalDate getCheckOut() {
            return checkOut;
        }

        // SET CHECK-OUT
        public void setCheckOut(LocalDate checkOut) {
            this.checkOut = checkOut;
        }

        // GET VALOR TOTAL
        public double getValorTotal() {
            return valorTotal;
        }

        // SET VALOR TOTAL
        public void setValorTotal(double valorTotal) {
            this.valorTotal = valorTotal;
        }
    }

