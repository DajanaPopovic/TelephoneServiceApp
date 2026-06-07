package dao;

import model.Racun;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RacunDAO {
    private Connection connection;

    public RacunDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajRacun(Racun racun) throws SQLException {
        String sql = "{CALL dodajRacunProc(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setDouble(1, racun.getIznos());
            stmt.setDate(2, new java.sql.Date(racun.getDatumPlacanja().getTime()));
            stmt.setString(3, racun.getNacinPlacanja());
            stmt.setInt(4, racun.getKupacId());
            stmt.setInt(5, racun.getZaposleniId());
            stmt.registerOutParameter(6, Types.INTEGER);

            stmt.executeUpdate();
            racun.setIdRacun(stmt.getInt(6));
        }
    }

    // READ by ID
    public Racun getRacun(int idRacun) throws SQLException {
        String sql = "{CALL getRacunProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idRacun);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Racun(
                            rs.getInt("idRACUN"),
                            rs.getDouble("Iznos"),
                            rs.getDate("DatumPlacanja"),
                            rs.getString("NacinPlacanja"),
                            rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                            rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK")
                    );
                }
            }
        }
        return null;
    }

    // READ all
    public List<Racun> getSviRacuni() throws SQLException {
        List<Racun> lista = new ArrayList<>();
        String sql = "{CALL getSviRacuniProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Racun(
                        rs.getInt("idRACUN"),
                        rs.getDouble("Iznos"),
                        rs.getDate("DatumPlacanja"),
                        rs.getString("NacinPlacanja"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK")
                ));
            }
        }
        return lista;
    }

    // UPDATE
    public void azurirajRacun(Racun racun) throws SQLException {
        String sql = "{CALL azurirajRacunProc(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, racun.getIdRacun());
            stmt.setDouble(2, racun.getIznos());
            stmt.setDate(3, new java.sql.Date(racun.getDatumPlacanja().getTime()));
            stmt.setString(4, racun.getNacinPlacanja());
            stmt.setInt(5, racun.getKupacId());
            stmt.setInt(6, racun.getZaposleniId());
            stmt.executeUpdate();
        }
    }

    // DELETE
    public void obrisiRacun(int idRacun) throws SQLException {
        String sql = "{CALL obrisiRacunProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idRacun);
            stmt.executeUpdate();
        }
    }
}


