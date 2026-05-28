package com.davi.hotel.dao;

import com.davi.hotel.model.Quartos;
import com.davi.hotel.utils.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuartoDAOImpl implements CrudDAO<Quartos> {

    @Override
    public void inserir(Quartos quarto) {

        String sql =
                "INSERT INTO rooms(number, type, daily_rate, status) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, quarto.getNumero());
            stmt.setString(2, quarto.getTipo());
            stmt.setDouble(3, quarto.getDiaria());
            stmt.setString(4, quarto.getStatus());

            stmt.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Quartos quarto) {

        String sql =
                "UPDATE rooms SET number=?, type=?, daily_rate=?, status=? WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, quarto.getNumero());
            stmt.setString(2, quarto.getTipo());
            stmt.setDouble(3, quarto.getDiaria());
            stmt.setString(4, quarto.getStatus());
            stmt.setInt(5, quarto.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void excluir(int id) {

        String sql = "DELETE FROM rooms WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public List<Quartos> listar() {

        List<Quartos> lista = new ArrayList<>();

        String sql = "SELECT * FROM rooms";

        try (
                Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Quartos q = new Quartos();

                q.setId(rs.getInt("id"));
                q.setNumero(rs.getInt("number"));
                q.setTipo(rs.getString("type"));
                q.setDiaria(rs.getDouble("daily_rate"));
                q.setStatus(rs.getString("status"));

                lista.add(q);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Quartos buscarPorId(int id) {

        String sql = "SELECT * FROM rooms WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Quartos q = new Quartos();

                q.setId(rs.getInt("id"));
                q.setNumero(rs.getInt("number"));
                q.setType(rs.getString("type"));
                q.setDiaria(rs.getDouble("daily_rate"));
                q.setStatus(rs.getString("status"));

                return q;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
}