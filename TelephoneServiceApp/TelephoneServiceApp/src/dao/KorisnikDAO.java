package dao;

import model.Korisnik;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KorisnikDAO {

    private final Connection connection;

    public KorisnikDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajKorisnik(Korisnik korisnik) throws SQLException {
        String sql = "{CALL dodajKorisnikProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, korisnik.getIdKorisnik());
            stmt.setString(2, korisnik.getIme());
            stmt.setString(3, korisnik.getPrezime());
            stmt.execute();
        }
    }

    // READ single
    public Korisnik getKorisnik(int idKorisnik) throws SQLException {
        String sql = "{CALL getKorisnikProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idKorisnik);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Korisnik(
                            rs.getInt("idKorisnik"),
                            rs.getString("ime"),
                            rs.getString("prezime")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Korisnik> getSviKorisnici() throws SQLException {
        List<Korisnik> korisnici = new ArrayList<>();
        String sql = "{CALL getSviKorisniciProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Korisnik k = new Korisnik(
                        rs.getInt("idKorisnik"),
                        rs.getString("ime"),
                        rs.getString("prezime")
                );
                korisnici.add(k);
            }
        }
        return korisnici;
    }

    // UPDATE
    public void azurirajKorisnik(Korisnik korisnik) throws SQLException {
        String sql = "{CALL azurirajKorisnikProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, korisnik.getIdKorisnik());
            stmt.setString(2, korisnik.getIme());
            stmt.setString(3, korisnik.getPrezime());
            stmt.execute();
        }
    }

    // DELETE
    public void obrisiKorisnik(int idKorisnik) throws SQLException {
        String sql = "{CALL obrisiKorisnikProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idKorisnik);
            stmt.execute();
        }
    }
}

