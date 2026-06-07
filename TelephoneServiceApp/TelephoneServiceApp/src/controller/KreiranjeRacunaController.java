package controller;

import dao.DBConnection;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.StavkaRacuna;
import javafx.beans.property.SimpleStringProperty;
import java.util.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class KreiranjeRacunaController {

    @FXML private TableView<StavkaRacuna> stavkeTable;
    @FXML private TableColumn<StavkaRacuna, String> opisColumn;
    @FXML private TableColumn<StavkaRacuna, Double> kolicinaColumn;
    @FXML private TableColumn<StavkaRacuna, Double> cijenaColumn;
    @FXML private Label ukupnaCijenaLabel;
    @FXML private ComboBox<Integer> kupacComboBox;
    @FXML private ComboBox<Integer> zaposleniComboBox;

    private ObservableList<StavkaRacuna> stavke = FXCollections.observableArrayList();
    private double ukupnaCijena = 0;

    @FXML
    public void initialize() {
        opisColumn.setCellValueFactory(param -> new SimpleStringProperty(param.getValue().toString()));
        kolicinaColumn.setCellValueFactory(new PropertyValueFactory<>("kolicina"));
        cijenaColumn.setCellValueFactory(new PropertyValueFactory<>("ukupnaCijena"));

        stavkeTable.setItems(stavke);
        kupacComboBox.setItems(FXCollections.observableArrayList(getSviKupci()));
        zaposleniComboBox.setItems(FXCollections.observableArrayList(getSviZaposleni()));

        nacinPlacanjaComboBox.getItems().addAll("kartica", "gotovina", "online");
        nacinPlacanjaComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void handleDodajStavku() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DodajStavku.fxml"));
        Parent root = loader.load();

        DodajStavkuController controller = loader.getController();
        controller.setParentController(this);

        Stage stage = new Stage();
        stage.setTitle("Dodavanje Stavke");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void dodajStavku(StavkaRacuna stavka) {
        stavke.add(stavka);
        ukupnaCijena += stavka.getUkupnaCijena();
        ukupnaCijenaLabel.setText(String.format("Ukupna cijena: %.2f ", ukupnaCijena));
    }

    @FXML
    private ComboBox<String> nacinPlacanjaComboBox;

    @FXML
    private void handleSacuvajRacun() {
        Integer kupacId = kupacComboBox.getValue();
        Integer korisnikId = zaposleniComboBox.getValue();
        String nacinPlacanja = nacinPlacanjaComboBox.getValue();

        if (kupacId == null || korisnikId == null || nacinPlacanja == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Molimo izaberite kupca, korisnika i način plaćanja!");
            alert.show();
            return;
        }

        if (ukupnaCijena <= 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Ukupna cijena mora biti veća od 0!");
            alert.show();
            return;
        }

        String insertRacunSQL = "INSERT INTO RACUN (Iznos, DatumPlacanja, NacinPlacanja, KUPAC_KORISNIK_idKORISNIK, ZAPOSLENI_KORISNIK_idKORISNIK) VALUES (?, ?, ?, ?, ?)";
        String insertStavkaSQL = """
        INSERT INTO stavka_racuna (
            kolicina,
            ukupna_cijena,
            idRACUN,
            idTELEFON,
            OPREMA_idOPREMA,
            TELEFON_has_POPRAVKA_TELEFON_idTELEFON,
            TELEFON_has_POPRAVKA_POPRAVKA_idPOPRAVKA,
            OPREMA_has_POPRAVKA_POPRAVKA_idPOPRAVKA,
            OPREMA_has_POPRAVKA_OPREMA_idOPREMA
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            PreparedStatement racunStmt = conn.prepareStatement(insertRacunSQL, Statement.RETURN_GENERATED_KEYS);
            racunStmt.setDouble(1, ukupnaCijena);
            racunStmt.setDate(2, new java.sql.Date(System.currentTimeMillis())); // koristi trenutni datum, može i iz DatePicker-a
            racunStmt.setString(3, nacinPlacanja);
            racunStmt.setInt(4, kupacId);
            racunStmt.setInt(5, korisnikId);
            racunStmt.executeUpdate();

            ResultSet rs = racunStmt.getGeneratedKeys();
            int racunId = -1;
            if (rs.next()) {
                racunId = rs.getInt(1);
            } else {
                throw new SQLException("Nije moguće dobiti ID novog računa.");
            }


            PreparedStatement stavkaStmt = conn.prepareStatement(insertStavkaSQL);
            for (StavkaRacuna stavka : stavke) {
                stavkaStmt.setDouble(1, stavka.getKolicina());
                stavkaStmt.setDouble(2, stavka.getUkupnaCijena());
                stavkaStmt.setInt(3, racunId);
                stavkaStmt.setObject(4, stavka.getTelefonId(), java.sql.Types.INTEGER);
                stavkaStmt.setObject(5, stavka.getOpremaId(), java.sql.Types.INTEGER);
                stavkaStmt.setObject(6, stavka.getTelefonPopravkaTelefonId(), java.sql.Types.INTEGER);
                stavkaStmt.setObject(7, stavka.getTelefonPopravkaPopravkaId(), java.sql.Types.INTEGER);
                stavkaStmt.setObject(8, stavka.getOpremaPopravkaPopravkaId(), java.sql.Types.INTEGER);
                stavkaStmt.setObject(9, stavka.getOpremaPopravkaOpremaId(), java.sql.Types.INTEGER);

                stavkaStmt.addBatch();
            }


            stavkaStmt.executeBatch();
            conn.commit();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Račun je uspješno sačuvan!");
            alert.show();

            stavke.clear();
            ukupnaCijena = 0;
            ukupnaCijenaLabel.setText("Ukupna cijena: 0.00 ");

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR, "Greška prilikom čuvanja računa.");
            alert.show();
        }
    }




    private List<Integer> getSviKupci() {
        List<Integer> ids = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT idKORISNIK FROM kupac")) {
            while (rs.next()) {
                ids.add(rs.getInt("idKORISNIK"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ids;
    }

    private List<Integer> getSviZaposleni() {
        List<Integer> ids = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT idKORISNIK FROM zaposleni")) {
            while (rs.next()) {
                ids.add(rs.getInt("idKORISNIK"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ids;
    }
}


