package com.davi.hotel.dao;

import com.davi.hotel.model.Hospedes;

import com.davi.hotel.model.Quartos;

import com.davi.hotel.model.Reservas;

import com.davi.hotel.utils.ConnectionFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOImpl implements ReservaDAO {

    @Override
    public void inserir(Reservas reserva) {

        String sql =
                "INSERT INTO reservations " +
                        "(guest_id, room_id, check_in, check_out, total_amount) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setInt(
                    1,
                    reserva.getHospede().getId()
            );

            stmt.setInt(
                    2,
                    reserva.getQuarto().getId()
            );

            stmt.setDate(
                    3,
                    Date.valueOf(reserva.getCheckIn())
            );

            stmt.setDate(
                    4,
                    Date.valueOf(reserva.getCheckOut())
            );

            stmt.setDouble(
                    5,
                    reserva.getValorTotal()
            );

            stmt.executeUpdate();

            System.out.println("Reserva salva!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Reservas reserva) {

        String sql =
                "UPDATE reservations SET " +
                        "guest_id=?, room_id=?, check_in=?, check_out=?, total_amount=? " +
                        "WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setInt(
                    1,
                    reserva.getHospede().getId()
            );

            stmt.setInt(
                    2,
                    reserva.getQuarto().getId()
            );

            stmt.setDate(
                    3,
                    Date.valueOf(reserva.getCheckIn())
            );

            stmt.setDate(
                    4,
                    Date.valueOf(reserva.getCheckOut())
            );

            stmt.setDouble(
                    5,
                    reserva.getValorTotal()
            );

            stmt.setInt(
                    6,
                    reserva.getId()
            );

            stmt.executeUpdate();

            System.out.println("Reserva atualizada!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void excluir(int id) {

        String sql =
                "DELETE FROM reservations WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Reserva excluída!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<Reservas> listar() {

        List<Reservas> lista = new ArrayList<>();

        String sql = "SELECT * FROM reservations";

        try (
                Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Reservas reserva = new Reservas();

                reserva.setId(
                        rs.getInt("id")
                );

                // HÓSPEDE
                Hospedes hospede = new Hospedes();
                hospede.setId(
                        rs.getInt("guest_id")
                );

                reserva.setHospede(hospede);

                // QUARTO
                Quartos quarto = new Quartos();
                quarto.setId(
                        rs.getInt("room_id")
                );

                reserva.setQuarto(quarto);

                // DATAS
                reserva.setCheckIn(
                        rs.getDate("check_in").toLocalDate()
                );

                reserva.setCheckOut(
                        rs.getDate("check_out").toLocalDate()
                );

                // TOTAL
                reserva.setValorTotal(
                        rs.getDouble("total_amount")
                );

                lista.add(reserva);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Reservas buscarPorId(int id) {

        String sql =
                "SELECT * FROM reservations WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Reservas reserva = new Reservas();

                reserva.setId(
                        rs.getInt("id")
                );

                // HÓSPEDE
                Hospedes hospede = new Hospedes();

                hospede.setId(
                        rs.getInt("guest_id")
                );

                reserva.setHospedes(hospede);

                // QUARTO
                Quartos quarto = new Quartos();

                quarto.setId(
                        rs.getInt("room_id")
                );

                reserva.setQuarto(quarto);

                // DATAS
                reserva.setCheckIn(
                        rs.getDate("check_in").toLocalDate()
                );

                reserva.setCheckOut(
                        rs.getDate("check_out").toLocalDate()
                );

                // VALOR
                reserva.setValorTotal(
                        rs.getDouble("total_amount")
                );

                return reserva;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
}