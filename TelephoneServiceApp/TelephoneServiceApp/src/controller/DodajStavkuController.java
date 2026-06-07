package controller;

import dao.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.*;

import java.sql.Connection;

public class DodajStavkuController {

    @FXML private ComboBox<Telefon> telefonCombo;
    @FXML private ComboBox<Oprema> opremaCombo;
    @FXML private ComboBox<TelefonHasPopravka> popravkaTelefonCombo;
    @FXML private ComboBox<OpremaHasPopravka> popravkaOpremaCombo;
    @FXML private TextField kolicinaField;
    @FXML private Label statusLabel;

    private TelefonDAO telefonDAO;
    private OpremaDAO opremaDAO;
    private TelefonHasPopravkaDAO telefonPopravkaDAO;
    private OpremaHasPopravkaDAO opremaPopravkaDAO;

    private KreiranjeRacunaController parentController;

    public void setParentController(KreiranjeRacunaController parent) {
        this.parentController = parent;
    }

    @FXML
    public void initialize() {
        try {
            Connection connection = DBConnection.getConnection();

            telefonDAO = new TelefonDAO(connection);
            opremaDAO = new OpremaDAO(connection);
            telefonPopravkaDAO = new TelefonHasPopravkaDAO(connection);
            opremaPopravkaDAO = new OpremaHasPopravkaDAO(connection);

            ObservableList<Telefon> telefoni = FXCollections.observableArrayList(telefonDAO.getSviTelefoni());
            ObservableList<Oprema> opreme = FXCollections.observableArrayList(opremaDAO.getSvaOprema());
            ObservableList<TelefonHasPopravka> popravkeT = FXCollections.observableArrayList(telefonPopravkaDAO.getSviTelefonHasPopravka());
            ObservableList<OpremaHasPopravka> popravkeO = FXCollections.observableArrayList(opremaPopravkaDAO.getAllOpremaHasPopravka());

            telefonCombo.setItems(telefoni);
            opremaCombo.setItems(opreme);
            popravkaTelefonCombo.setItems(popravkeT);
            popravkaOpremaCombo.setItems(popravkeO);

        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Greška pri učitavanju podataka.");
        }
    }

    @FXML
    private void handleDodaj() {
        try {
            double kolicina = Double.parseDouble(kolicinaField.getText());

            StavkaRacuna stavka = new StavkaRacuna();
            stavka.setKolicina(kolicina);

            if (telefonCombo.getValue() != null) {
                Telefon t = telefonCombo.getValue();
                stavka.setTelefonId(t.getIdTelefon());
                stavka.setUkupnaCijena(t.getCijena() * kolicina);
            } else if (opremaCombo.getValue() != null) {
                Oprema o = opremaCombo.getValue();
                stavka.setOpremaId(o.getIdOprema());
                stavka.setUkupnaCijena(o.getCijena() * kolicina);
            } else if (popravkaTelefonCombo.getValue() != null) {
                TelefonHasPopravka p = popravkaTelefonCombo.getValue();
                stavka.setTelefonPopravkaTelefonId(p.getTelefonId());
                stavka.setTelefonPopravkaPopravkaId(p.getPopravkaId());
                stavka.setUkupnaCijena(p.getCijena() * kolicina);
            } else if (popravkaOpremaCombo.getValue() != null) {
                OpremaHasPopravka p = popravkaOpremaCombo.getValue();
                stavka.setOpremaPopravkaOpremaId(p.getOpremaId());
                stavka.setOpremaPopravkaPopravkaId(p.getPopravkaId());
                stavka.setUkupnaCijena(p.getCijena() * kolicina);
            } else {
                statusLabel.setText("Morate izabrati stavku.");
                return;
            }

            parentController.dodajStavku(stavka);
            ((Stage) kolicinaField.getScene().getWindow()).close();

        } catch (NumberFormatException e) {
            statusLabel.setText("Unesite ispravnu količinu.");
        } catch (Exception e) {
            statusLabel.setText("Greška pri dodavanju stavke.");
            e.printStackTrace();
        }
    }
}
