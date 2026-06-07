package dao;

import model.OpremaHasPopravka;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OpremaHasPopravkaDAO {

    private final Connection connection;

    public OpremaHasPopravkaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajOpremaHasPopravka(OpremaHasPopravka ohp) throws SQLException {
        String sql = "{CALL dodajOpremaHasPopravkaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, ohp.getPopravkaId());
            stmt.setInt(2, ohp.getOpremaId());
            stmt.setString(3, ohp.getOpis());

            // java.util.Date -> java.sql.Date
            java.util.Date utilDate = ohp.getDatumZavrsetka();
            if (utilDate != null) {
                stmt.setDate(4, new java.sql.Date(utilDate.getTime()));
            } else {
                stmt.setDate(4, null);
            }

            stmt.setDouble(5, ohp.getCijena());

            stmt.execute();
        }
    }

    // READ ONE
    public OpremaHasPopravka getOpremaHasPopravka(int idOprema, int idPopravka) throws SQLException {
        String sql = "{CALL getOpremaHasPopravkaProc(?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idOprema);
            stmt.setInt(2, idPopravka);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    java.sql.Date sqlDate = rs.getDate("datumZavrsetka");
                    java.util.Date utilDate = sqlDate != null ? new java.util.Date(sqlDate.getTime()) : null;

                    return new OpremaHasPopravka(
                            rs.getInt("idOPREMA"),
                            rs.getInt("idPOPRAVKA"),
                            rs.getString("opis"),
                            utilDate,
                            rs.getDouble("cijena")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<OpremaHasPopravka> getAllOpremaHasPopravka() throws SQLException {
        List<OpremaHasPopravka> lista = new ArrayList<>();
        String sql = "{CALL getAllOpremaHasPopravkaProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                java.sql.Date sqlDate = rs.getDate("datumZavrsetka");
                java.util.Date utilDate = sqlDate != null ? new java.util.Date(sqlDate.getTime()) : null;

                lista.add(new OpremaHasPopravka(
                        rs.getInt("idOPREMA"),
                        rs.getInt("idPOPRAVKA"),
                        rs.getString("opis"),
                        utilDate,
                        rs.getDouble("cijena")
                ));
            }
        }
        return lista;
    }

    // UPDATE
    public void azurirajOpremaHasPopravka(OpremaHasPopravka ohp) throws SQLException {
        String sql = "{CALL azurirajOpremaHasPopravkaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, ohp.getOpremaId());
            stmt.setInt(2, ohp.getPopravkaId());
            stmt.setString(3, ohp.getOpis());

            java.util.Date utilDate = ohp.getDatumZavrsetka();
            if (utilDate != null) {
                stmt.setDate(4, new java.sql.Date(utilDate.getTime()));
            } else {
                stmt.setDate(4, null);
            }

            stmt.setDouble(5, ohp.getCijena());

            stmt.execute();
        }
    }

    // DELETE
    public void obrisiOpremaHasPopravka(int idOprema, int idPopravka) throws SQLException {
        String sql = "{CALL obrisiOpremaHasPopravkaProc(?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idOprema);
            stmt.setInt(2, idPopravka);
            stmt.execute();
        }
    }
}


