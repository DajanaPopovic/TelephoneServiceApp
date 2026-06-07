package dao;

import model.Brend;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BrendDAO {

    private final Connection connection;

    public BrendDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajBrend(Brend brend) throws SQLException {
        String sql = "{CALL dodajBrendProc(?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, brend.getIdBrend());
            stmt.setString(2, brend.getNaziv());
            stmt.setString(3, brend.getZemljaPorijekla());
            stmt.setString(4, brend.getGodinaOsnivanja());
            stmt.execute();
        }
    }

    // READ single
    public Brend getBrend(int idBrend) throws SQLException {
        String sql = "{CALL getBrendProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idBrend);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Brend(
                            rs.getInt("idBrend"),
                            rs.getString("naziv"),
                            rs.getString("zemljaPorijekla"),
                            rs.getString("godinaOsnivanja")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Brend> getSviBrendovi() throws SQLException {
        List<Brend> brendovi = new ArrayList<>();
        String sql = "{CALL getSviBrendoviProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Brend b = new Brend(
                        rs.getInt("idBrend"),
                        rs.getString("naziv"),
                        rs.getString("zemljaPorijekla"),
                        rs.getString("godinaOsnivanja")
                );
                brendovi.add(b);
            }
        }
        return brendovi;
    }

    // UPDATE
    public void azurirajBrend(Brend brend) throws SQLException {
        String sql = "{CALL azurirajBrendProc(?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, brend.getIdBrend());
            stmt.setString(2, brend.getNaziv());
            stmt.setString(3, brend.getZemljaPorijekla());
            stmt.setString(4, brend.getGodinaOsnivanja());
            stmt.execute();
        }
    }

    // DELETE
    public void obrisiBrend(int idBrend) throws SQLException {
        String sql = "{CALL obrisiBrendProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idBrend);
            stmt.execute();
        }
    }
}



