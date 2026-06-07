package dao;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TelefonDAO {

    private final Connection connection;

    public TelefonDAO(Connection connection) {
        this.connection = connection;
    }

    // CREATE
    public void dodajTelefon(Telefon telefon) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL dodaj_telefon(?, ?, ?, ?, ?)}")) {
            stmt.setInt(1, telefon.getIdTelefon());
            stmt.setDouble(2, telefon.getCijena());
            stmt.setString(3, telefon.getSpecifikacije());
            stmt.setInt(4, telefon.getIdBrend());
            stmt.setInt(5, telefon.getIdModel());
            stmt.executeUpdate();
        }
    }

    // READ
    public Telefon getTelefon(int idTelefon) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL get_telefon(?)}")) {
            stmt.setInt(1, idTelefon);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Telefon(
                            rs.getInt("idTelefon"),
                            rs.getDouble("cijena"),
                            rs.getString("specifikacije"),
                            rs.getInt("idBrend"),
                            rs.getInt("idModel")
                    );
                }
            }
        }
        return null;
    }

    // READ ALL
    public List<Telefon> getSviTelefoni() throws SQLException {
        List<Telefon> telefoni = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vw_svi_telefoni")) {
            while (rs.next()) {
                telefoni.add(new Telefon(
                        rs.getInt("idTelefon"),
                        rs.getDouble("cijena"),
                        rs.getString("specifikacije"),
                        rs.getInt("idBrend"),
                        rs.getInt("idModel")
                ));
            }
        }
        return telefoni;
    }

    // UPDATE
    public boolean azurirajTelefon(Telefon telefon) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL azuriraj_telefon(?, ?, ?, ?, ?)}")) {
            stmt.setInt(1, telefon.getIdTelefon());
            stmt.setDouble(2, telefon.getCijena());
            stmt.setString(3, telefon.getSpecifikacije());
            stmt.setInt(4, telefon.getIdBrend());
            stmt.setInt(5, telefon.getIdModel());
            return stmt.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean obrisiTelefon(int idTelefon) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL obrisi_telefon(?)}")) {
            stmt.setInt(1, idTelefon);
            return stmt.executeUpdate() > 0;
        }
    }

    // FILTER
    public List<Telefon> filtrirajTelefone(Integer idModel, Integer idBrend, Double maxCijena) throws SQLException {
        List<Telefon> telefoni = new ArrayList<>();
        try (CallableStatement stmt = connection.prepareCall("{CALL filtriraj_telefone(?, ?, ?)}")) {
            if (idModel != null) stmt.setInt(1, idModel); else stmt.setNull(1, Types.INTEGER);
            if (idBrend != null) stmt.setInt(2, idBrend); else stmt.setNull(2, Types.INTEGER);
            if (maxCijena != null) stmt.setDouble(3, maxCijena); else stmt.setNull(3, Types.DOUBLE);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Telefon t = new Telefon(
                        rs.getInt("idTelefon"),
                        rs.getDouble("cijena"),
                        rs.getString("specifikacije"),
                        rs.getInt("idBrend"),
                        rs.getInt("idModel")
                );
                telefoni.add(t);
            }
        }
        return telefoni;
    }

    // SEARCH by naziv modela
    public List<Telefon> pretraziPoNazivuModela(String nazivModela) throws SQLException {
        List<Telefon> telefoni = new ArrayList<>();
        try (CallableStatement stmt = connection.prepareCall("{CALL pretrazi_po_modelu(?)}")) {
            stmt.setString(1, nazivModela);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                telefoni.add(new Telefon(
                        rs.getInt("idTelefon"),
                        rs.getDouble("cijena"),
                        rs.getString("specifikacije"),
                        rs.getInt("idBrend"),
                        rs.getInt("idModel")
                ));
            }
        }
        return telefoni;
    }

    // VIEW - stanje telefona
    public List<TelefonStanjeDTO> getStanjeTelefona() throws SQLException {
        List<TelefonStanjeDTO> lista = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vw_stanje_telefona")) {
            while (rs.next()) {
                lista.add(new TelefonStanjeDTO(
                        rs.getInt("idTelefon"),
                        rs.getString("model"),
                        rs.getString("brend"),
                        rs.getString("specifikacije"),
                        rs.getDouble("cijena"),
                        rs.getDouble("kolicina")
                ));
            }
        }
        return lista;
    }

    public int getIdBrendaPoNazivu(String naziv) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL get_id_brenda(?)}")) {
            stmt.setString(1, naziv);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("idBrend");
        }
        throw new SQLException("Brend nije pronađen");
    }

    public int getIdModelaPoNazivu(String naziv) throws SQLException {
        try (CallableStatement stmt = connection.prepareCall("{CALL get_id_modela(?)}")) {
            stmt.setString(1, naziv);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt("idModel");
        }
        throw new SQLException("Model nije pronađen");
    }

    public List<String> getNaziviBrendova() throws SQLException {
        List<String> lista = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vw_nazivi_brendova")) {
            while (rs.next()) lista.add(rs.getString("naziv"));
        }
        return lista;
    }

    public List<String> getNaziviModela() throws SQLException {
        List<String> lista = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vw_nazivi_modela")) {
            while (rs.next()) lista.add(rs.getString("naziv"));
        }
        return lista;
    }


    public List<TelefonDTO> getTelefoniDTO() throws SQLException {
        List<TelefonDTO> lista = new ArrayList<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM vw_telefoni_dto")) {
            while (rs.next()) {
                lista.add(new TelefonDTO(
                        rs.getInt("idTelefon"),
                        rs.getString("model_naziv"),
                        rs.getString("brend_naziv")
                ));
            }
        }
        return lista;
    }
}


