package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.Racun;
import dao.DBConnection;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PregledRacunaController {

    @FXML private TableView<Racun> racuniTableView;
    @FXML private TableColumn<Racun, Integer> idColumn;
    @FXML private TableColumn<Racun, Double> iznosColumn;
    @FXML private TableColumn<Racun, Date> datumColumn;
    @FXML private TableColumn<Racun, String> nacinPlacanjaColumn;
    @FXML private TableColumn<Racun, Integer> kupacColumn;
    @FXML private TableColumn<Racun, Integer> zaposleniColumn;
    @FXML private TableColumn<Racun, Void> akcijaColumn;

    @FXML
    public void initialize() throws IOException{
        idColumn.setCellValueFactory(new PropertyValueFactory<>("idRacun"));
        iznosColumn.setCellValueFactory(new PropertyValueFactory<>("iznos"));
        datumColumn.setCellValueFactory(new PropertyValueFactory<>("datumPlacanja"));
        nacinPlacanjaColumn.setCellValueFactory(new PropertyValueFactory<>("nacinPlacanja"));
        kupacColumn.setCellValueFactory(new PropertyValueFactory<>("kupacId"));
        zaposleniColumn.setCellValueFactory(new PropertyValueFactory<>("zaposleniId"));

        ucitajRacune();
        dodajAkcijeUTabelu();
    }

    private void ucitajRacune() {
        List<Racun> lista = new ArrayList<>();
        String sql = "SELECT * FROM RACUN";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Racun racun = new Racun(
                        rs.getInt("idRACUN"),
                        rs.getDouble("Iznos"),
                        rs.getDate("DatumPlacanja"),
                        rs.getString("NacinPlacanja"),
                        rs.getInt("KUPAC_KORISNIK_idKORISNIK"),
                        rs.getInt("ZAPOSLENI_KORISNIK_idKORISNIK")
                );
                lista.add(racun);
            }

            racuniTableView.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void dodajAkcijeUTabelu() throws IOException {
        akcijaColumn.setCellFactory(col -> new TableCell<>() {
            private final Button btnStorniraj = new Button("Storniraj");
            private final Button btnDetalji = new Button("Detalji");
            private final HBox box = new HBox(10, btnStorniraj, btnDetalji);

            {
                btnStorniraj.setOnAction(event -> {
                    Racun racun = getTableView().getItems().get(getIndex());
                    obrisiRacun(racun);
                });

                btnDetalji.setOnAction(event -> {
                    Racun racun = getTableView().getItems().get(getIndex());
                    prikaziDetalje(racun.getIdRacun());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setGraphic(null);
                else setGraphic(box);
            }
        });
    }

    private void obrisiRacun(Racun racun) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Da li želite da obrišete ovaj račun?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try (Connection conn = DBConnection.getConnection()) {

                    try (PreparedStatement ps1 = conn.prepareStatement("DELETE FROM stavka_racuna WHERE idRACUN = ?")) {
                        ps1.setInt(1, racun.getIdRacun());
                        ps1.executeUpdate();
                    }

                    try (PreparedStatement ps2 = conn.prepareStatement("DELETE FROM RACUN WHERE idRACUN = ?")) {
                        ps2.setInt(1, racun.getIdRacun());
                        ps2.executeUpdate();
                    }
                    racuniTableView.getItems().remove(racun);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void prikaziDetalje(int racunId)  {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DetaljiRacuna.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Detalji računa");

            DetaljiRacunaController controller = loader.getController();
            controller.setRacunId(racunId);

            stage.show();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

}
