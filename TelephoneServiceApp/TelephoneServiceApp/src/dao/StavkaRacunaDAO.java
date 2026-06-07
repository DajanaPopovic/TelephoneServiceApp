package dao;

import model.StavkaRacuna;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StavkaRacunaDAO {

    private final Connection connection;

    public StavkaRacunaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajStavku(StavkaRacuna stavka) throws SQLException {
        String sql = "{CALL dodajStavkuProc(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setDouble(1, stavka.getKolicina());
            stmt.setDouble(2, stavka.getUkupnaCijena());
            stmt.setInt(3, stavka.getRacunId());

            if (stavka.getTelefonId() != null)
                stmt.setInt(4, stavka.getTelefonId());
            else
                stmt.setNull(4, Types.INTEGER);

            if (stavka.getOpremaId() != null)
                stmt.setInt(5, stavka.getOpremaId());
            else
                stmt.setNull(5, Types.INTEGER);

            if (stavka.getTelefonPopravkaTelefonId() != null)
                stmt.setInt(6, stavka.getTelefonPopravkaTelefonId());
            else
                stmt.setNull(6, Types.INTEGER);

            if (stavka.getTelefonPopravkaPopravkaId() != null)
                stmt.setInt(7, stavka.getTelefonPopravkaPopravkaId());
            else
                stmt.setNull(7, Types.INTEGER);

            if (stavka.getOpremaPopravkaPopravkaId() != null)
                stmt.setInt(8, stavka.getOpremaPopravkaPopravkaId());
            else
                stmt.setNull(8, Types.INTEGER);

            if (stavka.getOpremaPopravkaOpremaId() != null)
                stmt.setInt(9, stavka.getOpremaPopravkaOpremaId());
            else
                stmt.setNull(9, Types.INTEGER);

            stmt.registerOutParameter(10, Types.INTEGER);

            stmt.executeUpdate();
            stavka.setIdStavkaRacuna(stmt.getInt(10));
        }
    }

    // READ all
    public List<StavkaRacuna> getSveStavke() throws SQLException {
        List<StavkaRacuna> lista = new ArrayList<>();
        String sql = "{CALL getSveStavkeProc()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                StavkaRacuna s = new StavkaRacuna(
                        rs.getInt("idStavkaRacuna"),
                        rs.getDouble("kolicina"),
                        rs.getDouble("ukupnaCijena"),
                        rs.getInt("racunId"),
                        rs.getObject("telefonId") != null ? rs.getInt("telefonId") : null,
                        rs.getObject("opremaId") != null ? rs.getInt("opremaId") : null,
                        rs.getObject("telefonPopravkaTelefonId") != null ? rs.getInt("telefonPopravkaTelefonId") : null,
                        rs.getObject("telefonPopravkaPopravkaId") != null ? rs.getInt("telefonPopravkaPopravkaId") : null,
                        rs.getObject("opremaPopravkaPopravkaId") != null ? rs.getInt("opremaPopravkaPopravkaId") : null,
                        rs.getObject("opremaPopravkaOpremaId") != null ? rs.getInt("opremaPopravkaOpremaId") : null
                );
                lista.add(s);
            }
        }
        return lista;
    }

    // DELETE
    public void obrisiStavku(int id) throws SQLException {
        String sql = "{CALL obrisiStavkuProc(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}


