package dao;

import model.Popravka;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PopravkaDAO {

    private final Connection connection;

    public PopravkaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public int dodajPopravku(Popravka popravka) throws SQLException {
        String sql = "{CALL dodajPopravkuProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, popravka.getKupacId());
            stmt.setInt(2, popravka.getZaposleniId());
            stmt.registerOutParameter(3, Types.INTEGER);

            stmt.execute();

            int idPopravka = stmt.getInt(3);
            popravka.setIdPopravka(idPopravka);
            return idPopravka;
        }
    }


    // READ po id
    public Popravka getPopravka(int idPopravka) throws SQLException {
        String sql = "{CALL getPopravkaProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idPopravka);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Popravka(
                            rs.getInt("idPOPRAVKA"),
                            rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                            rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK")
                    );
                }
            }
        }
        return null;
    }

    // READ svi
    public List<Popravka> getSvePopravke() throws SQLException {
        List<Popravka> lista = new ArrayList<>();
        String sql = "{CALL getSvePopravkeProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Popravka(
                        rs.getInt("idPOPRAVKA"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK")
                ));
            }
        }
        return lista;
    }

    // UPDATE
    public void azurirajPopravku(Popravka popravka) throws SQLException {
        String sql = "{CALL azurirajPopravkuProc(?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, popravka.getIdPopravka());
            stmt.setInt(2, popravka.getKupacId());
            stmt.setInt(3, popravka.getZaposleniId());
            stmt.execute();
        }
    }

    // DELETE
    public void obrisiPopravku(int idPopravka) throws SQLException {
        String sql = "{CALL obrisiPopravkuProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idPopravka);
            stmt.execute();
        }
    }
}
