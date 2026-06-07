package dao;

import model.PopravkaPrikazOprema;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PopravkaPrikazOpremaDAO {

    private Connection conn;

    public PopravkaPrikazOpremaDAO(Connection conn) {
        this.conn = conn;
    }

    public List<PopravkaPrikazOprema> getPopravkeUToku() throws SQLException {
        List<PopravkaPrikazOprema> lista = new ArrayList<>();
        String sql = "{CALL getPopravkeUTokuProc()}";

        try (CallableStatement stmt = conn.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new PopravkaPrikazOprema(
                        rs.getInt("idPOPRAVKA"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK"),
                        rs.getInt("idOPREMA"),
                        rs.getString("Opis"),
                        rs.getDate("DatumZavrsetka"),
                        rs.getDouble("Cijena")
                ));
            }
        }

        return lista;
    }

    public List<PopravkaPrikazOprema> getZavrsenePopravke() throws SQLException {
        List<PopravkaPrikazOprema> lista = new ArrayList<>();
        String sql = "{CALL getZavrsenePopravkeProc()}";

        try (CallableStatement stmt = conn.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new PopravkaPrikazOprema(
                        rs.getInt("idPOPRAVKA"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK"),
                        rs.getInt("idOPREMA"),
                        rs.getString("Opis"),
                        rs.getDate("DatumZavrsetka"),
                        rs.getDouble("Cijena")
                ));
            }
        }

        return lista;
    }
}

