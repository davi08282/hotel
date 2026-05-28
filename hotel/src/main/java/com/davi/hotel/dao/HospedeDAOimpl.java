package com.davi.hotel.dao;


import com.davi.hotel.model.Hospedes;
import com.davi.hotel.utils.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HospedeDAOImpl implements CrudDAO<Hospedes> {

    @Override
    public void inserir(Hospedes hospede) {

        String sql =
                "INSERT INTO guests(name, cpf, phone, email) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getTelefone());
            stmt.setString(4, hospede.getEmail());

            stmt.executeUpdate();

            System.out.println("Hóspede cadastrado!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void atualizar(Hospedes hospede) {

        String sql =
                "UPDATE guests SET name=?, cpf=?, phone=?, email=? WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, hospede.getNome());
            stmt.setString(2, hospede.getCpf());
            stmt.setString(3, hospede.getTelefone());
            stmt.setString(4, hospede.getEmail());
            stmt.setInt(5, hospede.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    @Override
    public void excluir(int id) {

        String sql = "DELETE FROM guests WHERE id=?";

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
    public List<Hospedes> listar() {

        List<Hospedes> lista = new ArrayList<>();

        String sql = "SELECT * FROM guests";

        try (
                Connection conn = ConnectionFactory.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                Hospedes h = new Hospedes();

                h.setId(rs.getInt("id"));
                h.setNome(rs.getString("name"));
                h.setCpf(rs.getString("cpf"));
                h.setTelefone(rs.getString("phone"));
                h.setEmail(rs.getString("email"));

                lista.add(h);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Hospedes buscarPorId(int id) {

        String sql = "SELECT * FROM guests WHERE id=?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Hospedes h = new Hospedes();

                h.setId(rs.getInt("id"));
                h.setNome(rs.getString("name"));
                h.setCpf(rs.getString("cpf"));
                h.setTelefone(rs.getString("phone"));
                h.setEmail(rs.getString("email"));

                return h;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
}