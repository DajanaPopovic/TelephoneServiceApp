package dao;

import model.Kupac;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KupacDAO {

    private final Connection connection;

    public KupacDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajKupca(Kupac kupac) throws SQLException {
        String sql = "{CALL dodajKupcaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, kupac.getIdKorisnik());
            stmt.setString(2, kupac.getIme());
            stmt.setString(3, kupac.getPrezime());
            stmt.setString(4, kupac.getAdresa());
            stmt.setString(5, kupac.getTelefon());
            stmt.execute();
        }
    }

    // READ single
    public Kupac getKupac(int idKorisnik) throws SQLException {
        String sql = "{CALL getKupacProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idKorisnik);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Kupac(
                            rs.getInt("idKorisnik"),
                            rs.getString("ime"),
                            rs.getString("prezime"),
                            rs.getString("adresa"),
                            rs.getString("telefon")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Kupac> getSviKupci() throws SQLException {
        List<Kupac> kupci = new ArrayList<>();
        String sql = "{CALL getSviKupciProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Kupac kupac = new Kupac(
                        rs.getInt("idKorisnik"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("adresa"),
                        rs.getString("telefon")
                );
                kupci.add(kupac);
            }
        }
        return kupci;
    }

    // UPDATE
    public void azurirajKupca(Kupac kupac) throws SQLException {
        String sql = "{CALL azurirajKupcaProc(?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, kupac.getIdKorisnik());
            stmt.setString(2, kupac.getIme());
            stmt.setString(3, kupac.getPrezime());
            stmt.setString(4, kupac.getAdresa());
            stmt.setString(5, kupac.getTelefon());
            stmt.execute();
        }
    }

    // DELETE
    public void obrisiKupca(int idKorisnik) throws SQLException {
        String sql = "{CALL obrisiKupcaProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idKorisnik);
            stmt.execute();
        }
    }
}

