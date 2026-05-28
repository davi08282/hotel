package com.davi.hotel.model;

public class Quartos {
    public void setNumero(int i) {
    }

    public class Quarto {

        private int id;
        private int numero;
        private String tipo;
        private double diaria;
        private String status;

        // CONSTRUTOR VAZIO
        public Quarto() {

        }

        // CONSTRUTOR COMPLETO
        public Quarto(int id, int numero, String tipo, double diaria, String status) {

            this.id = id;
            this.numero = numero;
            this.tipo = tipo;
            this.diaria = diaria;
            this.status = status;
        }

        // GETTERS E SETTERS

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getNumero() {
            return numero;
        }

        public void setNumero(int numero) {
            this.numero = numero;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
        }

        public double getDiaria() {
            return diaria;
        }

        public void setDiaria(double diaria) {
            this.diaria = diaria;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
