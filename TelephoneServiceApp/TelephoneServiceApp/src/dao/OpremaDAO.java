package dao;

import model.Oprema;
import model.OpremaStanjeDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OpremaDAO {

    private final Connection connection;

    public OpremaDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public boolean dodajOpremu(Oprema oprema) throws SQLException {
        String sql = "{CALL dodaj_opremu(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, oprema.getNaziv());
            stmt.setDouble(2, oprema.getCijena());
            stmt.setString(3, oprema.getTip());
            stmt.setInt(4, oprema.getIdTelefon());
            stmt.setInt(5, oprema.getIdBrend());
            stmt.setInt(6, oprema.getIdModel());
            return stmt.executeUpdate() > 0;
        }
    }

    // READ by ID
    public Oprema getOprema(int idOprema) throws SQLException {
        String sql = "{CALL get_oprema(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idOprema);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Oprema(
                            rs.getInt("idOprema"),
                            rs.getString("naziv"),
                            rs.getDouble("cijena"),
                            rs.getString("tip"),
                            rs.getInt("idTelefon"),
                            rs.getInt("idBrend"),
                            rs.getInt("idModel")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Oprema> getSvaOprema() throws SQLException {
        List<Oprema> lista = new ArrayList<>();
        String sql = "{CALL get_sva_oprema()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Oprema(
                        rs.getInt("idOprema"),
                        rs.getString("naziv"),
                        rs.getDouble("cijena"),
                        rs.getString("tip"),
                        rs.getInt("idTelefon"),
                        rs.getInt("idBrend"),
                        rs.getInt("idModel")
                ));
            }
        }
        return lista;
    }

    // UPDATE
    public void azurirajOpremu(Oprema oprema) throws SQLException {
        String sql = "{CALL azuriraj_opremu(?, ?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, oprema.getIdOprema());
            stmt.setString(2, oprema.getNaziv());
            stmt.setDouble(3, oprema.getCijena());
            stmt.setString(4, oprema.getTip());
            stmt.setInt(5, oprema.getIdTelefon());
            stmt.setInt(6, oprema.getIdBrend());
            stmt.setInt(7, oprema.getIdModel());
            if (stmt.executeUpdate() == 0) {
                throw new SQLException("Ažuriranje opreme nije uspelo, ID ne postoji.");
            }
        }
    }

    // DELETE
    public boolean obrisiOpremu(int idOprema) throws SQLException {
        String sql = "{CALL obrisi_opremu(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setInt(1, idOprema);
            return stmt.executeUpdate() > 0;
        }
    }

    // FILTRIRANJE
    public List<Oprema> filtrirajOpremu(String naziv, Double cijena, String tip, Integer idTelefon, Integer idBrend, Integer idModel) throws SQLException {
        List<Oprema> rezultat = new ArrayList<>();
        String sql = "{CALL filtriraj_opremu(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            if (naziv != null) stmt.setString(1, naziv); else stmt.setNull(1, Types.VARCHAR);
            if (cijena != null) stmt.setDouble(2, cijena); else stmt.setNull(2, Types.DECIMAL);
            if (tip != null) stmt.setString(3, tip); else stmt.setNull(3, Types.VARCHAR);
            if (idTelefon != null) stmt.setInt(4, idTelefon); else stmt.setNull(4, Types.INTEGER);
            if (idBrend != null) stmt.setInt(5, idBrend); else stmt.setNull(5, Types.INTEGER);
            if (idModel != null) stmt.setInt(6, idModel); else stmt.setNull(6, Types.INTEGER);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rezultat.add(new Oprema(
                            rs.getInt("idOprema"),
                            rs.getString("naziv"),
                            rs.getDouble("cijena"),
                            rs.getString("tip"),
                            rs.getInt("idTelefon"),
                            rs.getInt("idBrend"),
                            rs.getInt("idModel")
                    ));
                }
            }
        }
        return rezultat;
    }

    // PRETRAGA PO NAZIVU MODELA
    public List<Oprema> pretraziPoNazivuModela(String nazivModela) throws SQLException {
        List<Oprema> rezultat = new ArrayList<>();
        String sql = "{CALL pretrazi_po_nazivu_modela(?)}";
        try (CallableStatement stmt = connection.prepareCall(sql)) {
            stmt.setString(1, nazivModela);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rezultat.add(new Oprema(
                            rs.getInt("idOprema"),
                            rs.getString("naziv"),
                            rs.getDouble("cijena"),
                            rs.getString("tip"),
                            rs.getInt("idTelefon"),
                            rs.getInt("idBrend"),
                            rs.getInt("idModel")
                    ));
                }
            }
        }
        return rezultat;
    }

    // STANJE OPREME
    public List<OpremaStanjeDTO> getStanjeOpreme() throws SQLException {
        List<OpremaStanjeDTO> lista = new ArrayList<>();
        String sql = "{CALL get_stanje_opreme()}";
        try (CallableStatement stmt = connection.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                OpremaStanjeDTO dto = new OpremaStanjeDTO();
                dto.setIdOprema(rs.getInt("idOprema"));
                dto.setNaziv(rs.getString("naziv"));
                dto.setTip(rs.getString("tip"));
                dto.setModel(rs.getString("model_naziv"));
                dto.setBrend(rs.getString("brend_naziv"));
                dto.setCijena(rs.getDouble("cijena"));
                dto.setKolicina(rs.getDouble("kolicina"));
                lista.add(dto);
            }
        }
        return lista;
    }
}



