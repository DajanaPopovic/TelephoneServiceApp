package dao;

import model.PopravkaPrikazTelefoni;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PopravkaPrikazTelefoniDAO {

    private Connection conn;

    public PopravkaPrikazTelefoniDAO(Connection conn) {
        this.conn = conn;
    }

    public List<PopravkaPrikazTelefoni> getPopravkeUToku() throws SQLException {
        List<PopravkaPrikazTelefoni> lista = new ArrayList<>();
        String sql = "{CALL getPopravkeTelefoniUTokuProc()}";

        try (CallableStatement stmt = conn.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new PopravkaPrikazTelefoni(
                        rs.getInt("idPOPRAVKA"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK"),
                        rs.getInt("idTELEFON"),
                        rs.getString("Opis"),
                        rs.getDate("DatumZavrsetka"),
                        rs.getDouble("Cijena")
                ));
            }
        }

        return lista;
    }

    public List<PopravkaPrikazTelefoni> getZavrsenePopravke() throws SQLException {
        List<PopravkaPrikazTelefoni> lista = new ArrayList<>();
        String sql = "{CALL getZavrsenePopravkeTelefoniProc()}";

        try (CallableStatement stmt = conn.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new PopravkaPrikazTelefoni(
                        rs.getInt("idPOPRAVKA"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK"),
                        rs.getInt("idTELEFON"),
                        rs.getString("Opis"),
                        rs.getDate("DatumZavrsetka"),
                        rs.getDouble("Cijena")
                ));
            }
        }

        return lista;
    }
}
