package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.StavkaRacuna;
import dao.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetaljiRacunaController {

    @FXML private TableView<StavkaRacuna> stavkeTableView;

    @FXML private TableColumn<StavkaRacuna, Integer> idColumn;
    @FXML private TableColumn<StavkaRacuna, Double> kolicinaColumn;
    @FXML private TableColumn<StavkaRacuna, Double> cijenaColumn;
    @FXML private TableColumn<StavkaRacuna, Integer> telefonColumn;
    @FXML private TableColumn<StavkaRacuna, Integer> opremaColumn;
    @FXML private TableColumn<StavkaRacuna, Integer> popravkaTelColumn;
    @FXML private TableColumn<StavkaRacuna, Integer> popravkaOprColumn;

    private int racunId;

    public void setRacunId(int racunId) {
        this.racunId = racunId;
        ucitajStavkeZaRacun();
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("idStavkaRacuna"));
        kolicinaColumn.setCellValueFactory(new PropertyValueFactory<>("kolicina"));
        cijenaColumn.setCellValueFactory(new PropertyValueFactory<>("ukupnaCijena"));
        telefonColumn.setCellValueFactory(new PropertyValueFactory<>("telefonId"));
        opremaColumn.setCellValueFactory(new PropertyValueFactory<>("opremaId"));
        popravkaTelColumn.setCellValueFactory(new PropertyValueFactory<>("telefonPopravkaPopravkaId"));
        popravkaOprColumn.setCellValueFactory(new PropertyValueFactory<>("opremaPopravkaPopravkaId"));
    }

    private void ucitajStavkeZaRacun() {
        List<StavkaRacuna> stavke = new ArrayList<>();
        String sql = "SELECT * FROM stavka_racuna WHERE idRACUN = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, racunId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                StavkaRacuna s = new StavkaRacuna(
                        rs.getInt("idSTAVKA_RACUNA"),
                        rs.getDouble("kolicina"),
                        rs.getDouble("ukupna_cijena"),
                        rs.getInt("idRACUN"),
                        (Integer) rs.getObject("idTELEFON"),
                        (Integer) rs.getObject("OPREMA_idOPREMA"),
                        (Integer) rs.getObject("TELEFON_has_POPRAVKA_TELEFON_idTELEFON"),
                        (Integer) rs.getObject("TELEFON_has_POPRAVKA_POPRAVKA_idPOPRAVKA"),
                        (Integer) rs.getObject("OPREMA_has_POPRAVKA_POPRAVKA_idPOPRAVKA"),
                        (Integer) rs.getObject("OPREMA_has_POPRAVKA_OPREMA_idOPREMA")
                );
                stavke.add(s);
            }

            ObservableList<StavkaRacuna> lista = FXCollections.observableArrayList(stavke);
            stavkeTableView.setItems(lista);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
