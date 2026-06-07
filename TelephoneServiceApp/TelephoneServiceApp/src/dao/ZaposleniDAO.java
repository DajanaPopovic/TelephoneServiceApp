package dao;

import model.Zaposleni;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZaposleniDAO {
    private final Connection connection;

    public ZaposleniDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajZaposlenog(Zaposleni zaposleni) throws SQLException {
        String sql = "{CALL dodajZaposlenogProc(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, zaposleni.getIdKorisnik());
            stmt.setString(2, zaposleni.getIme());
            stmt.setString(3, zaposleni.getPrezime());
            stmt.setDouble(4, zaposleni.getPlata());
            stmt.setString(5, zaposleni.getKorisnickoIme());
            stmt.setString(6, zaposleni.getLozinka());
            stmt.executeUpdate();
        }
    }

    // READ all
    public List<Zaposleni> getSviZaposleni() throws SQLException {
        List<Zaposleni> lista = new ArrayList<>();
        String sql = "{CALL getSviZaposleniProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Zaposleni z = new Zaposleni(
                        rs.getInt("idKorisnik"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getDouble("plata"),
                        rs.getString("korisnickoIme"),
                        rs.getString("lozinka")
                );
                lista.add(z);
            }
        }
        return lista;
    }

    // READ by username & password
    public Zaposleni getZaposleniByUsernameAndPassword(String username, String password) throws SQLException {
        String sql = "{CALL getZaposleniByUsernameAndPasswordProc(?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Zaposleni(
                            rs.getInt("idKorisnik"),
                            rs.getString("ime"),
                            rs.getString("prezime"),
                            rs.getDouble("plata"),
                            rs.getString("korisnickoIme"),
                            rs.getString("lozinka")
                    );
                }
            }
        }
        return null;
    }
}


