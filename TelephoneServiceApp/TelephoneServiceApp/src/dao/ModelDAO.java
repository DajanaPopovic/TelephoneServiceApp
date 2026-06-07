package dao;

import model.Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModelDAO {

    private final Connection connection;

    public ModelDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajModel(Model model) throws SQLException {
        String sql = "{CALL dodajModelProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, model.getIdModel());
            stmt.setString(2, model.getNaziv());
            stmt.setDouble(3, model.getKolicina());
            stmt.execute();
        }
    }

    // READ single
    public Model getModel(int idModel) throws SQLException {
        String sql = "{CALL getModelProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idModel);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Model(
                            rs.getInt("idModel"),
                            rs.getString("naziv"),
                            rs.getDouble("kolicina")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Model> getSviModeli() throws SQLException {
        List<Model> modeli = new ArrayList<>();
        String sql = "{CALL getSviModeliProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Model model = new Model(
                        rs.getInt("idModel"),
                        rs.getString("naziv"),
                        rs.getDouble("kolicina")
                );
                modeli.add(model);
            }
        }
        return modeli;
    }

    // UPDATE
    public void azurirajModel(Model model) throws SQLException {
        String sql = "{CALL azurirajModelProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, model.getIdModel());
            stmt.setString(2, model.getNaziv());
            stmt.setDouble(3, model.getKolicina());
            stmt.execute();
        }
    }

    // DELETE
    public void obrisiModel(int idModel) throws SQLException {
        String sql = "{CALL obrisiModelProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idModel);
            stmt.execute();
        }
    }
}


