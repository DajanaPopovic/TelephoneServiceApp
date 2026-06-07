package dao;

import model.TelefonHasPopravka;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TelefonHasPopravkaDAO {
    private final Connection connection;

    public TelefonHasPopravkaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajTelefonHasPopravka(TelefonHasPopravka thp) throws SQLException {
        String sql = "{CALL dodajTelefonHasPopravkaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, thp.getTelefonId());
            stmt.setInt(2, thp.getPopravkaId());
            stmt.setString(3, thp.getOpis());
            stmt.setDate(4, new java.sql.Date(thp.getDatumZavrsetka().getTime()));
            stmt.setDouble(5, thp.getCijena());
            stmt.executeUpdate();
        }
    }

    // READ by keys
    public TelefonHasPopravka getTelefonHasPopravka(int telefonId, int popravkaId) throws SQLException {
        String sql = "{CALL getTelefonHasPopravkaProc(?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, telefonId);
            stmt.setInt(2, popravkaId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new TelefonHasPopravka(
                            rs.getInt("idTELEFON"),
                            rs.getInt("idPOPRAVKA"),
                            rs.getString("opis"),
                            rs.getDate("datumZavrsetka"),
                            rs.getDouble("cijena")
                    );
                }
            }
        }
        return null;
    }

    // READ all
    public List<TelefonHasPopravka> getSviTelefonHasPopravka() throws SQLException {
        List<TelefonHasPopravka> lista = new ArrayList<>();
        String sql = "{CALL getSviTelefonHasPopravkaProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new TelefonHasPopravka(
                        rs.getInt("idTELEFON"),
                        rs.getInt("idPOPRAVKA"),
                        rs.getString("opis"),
                        rs.getDate("datumZavrsetka"),
                        rs.getDouble("cijena")
                ));
            }
        }
        return lista;
    }

    // UPDATE
    public void azurirajTelefonHasPopravka(TelefonHasPopravka thp) throws SQLException {
        String sql = "{CALL azurirajTelefonHasPopravkaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, thp.getTelefonId());
            stmt.setInt(2, thp.getPopravkaId());
            stmt.setString(3, thp.getOpis());
            stmt.setDate(4, new java.sql.Date(thp.getDatumZavrsetka().getTime()));
            stmt.setDouble(5, thp.getCijena());
            stmt.executeUpdate();
        }
    }

    // DELETE
    public void obrisiTelefonHasPopravka(int telefonId, int popravkaId) throws SQLException {
        String sql = "{CALL obrisiTelefonHasPopravkaProc(?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, telefonId);
            stmt.setInt(2, popravkaId);
            stmt.executeUpdate();
        }
    }

    // READ zavrsene/ne-zavrsene
    public List<TelefonHasPopravka> getPopravkeUZavrsene(boolean zavrsene) throws SQLException {
        List<TelefonHasPopravka> lista = new ArrayList<>();
        String sql = "{CALL getPopravkeUZavrseneProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setBoolean(1, zavrsene);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new TelefonHasPopravka(
                            rs.getInt("idTELEFON"),
                            rs.getInt("idPOPRAVKA"),
                            rs.getString("opis"),
                            rs.getDate("datumZavrsetka"),
                            rs.getDouble("cijena")
                    ));
                }
            }
        }
        return lista;
    }
}

