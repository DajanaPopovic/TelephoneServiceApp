package controller;

import dao.PopravkaDAO;
import dao.TelefonHasPopravkaDAO;
import dao.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Popravka;
import model.TelefonHasPopravka;

import java.sql.Connection;
import java.util.Date;

public class UnosServisnogNalogaTelefonaController {

    @FXML private TextField kupacIdField;
    @FXML private TextField zaposleniIdField;
    @FXML private TextField telefonIdField;
    @FXML private TextField opisField;
    @FXML private DatePicker datumZavrsetkaPicker;
    @FXML private TextField cijenaField;
    @FXML private Label statusLabel;

    @FXML
    private void sacuvajNalog() {
        try {
            int kupacId = Integer.parseInt(kupacIdField.getText());
            int zaposleniId = Integer.parseInt(zaposleniIdField.getText());
            int telefonId = Integer.parseInt(telefonIdField.getText());
            String opis = opisField.getText();
            Date datumZavrsetka = java.sql.Date.valueOf(datumZavrsetkaPicker.getValue());
            double cijena = Double.parseDouble(cijenaField.getText());

            Connection conn = DBConnection.getConnection();
            PopravkaDAO popravkaDAO = new PopravkaDAO(conn);
            TelefonHasPopravkaDAO thpDAO = new TelefonHasPopravkaDAO(conn);

            Popravka p = new Popravka(0, kupacId, zaposleniId);
            int popravkaId = popravkaDAO.dodajPopravku(p);

            if (popravkaId <= 0) {
                statusLabel.setText("Neuspješno čuvanje popravke.");
                statusLabel.setStyle("-fx-text-fill: red;");
                return;
            }


            TelefonHasPopravka thp = new TelefonHasPopravka(
                    telefonId,
                    popravkaId,
                    opis,
                    datumZavrsetka,
                    cijena
            );
            thpDAO.dodajTelefonHasPopravka(thp);

            statusLabel.setText("Servisni nalog uspješno sačuvan.");
            statusLabel.setStyle("-fx-text-fill: green;");

            kupacIdField.clear();
            zaposleniIdField.clear();
            telefonIdField.clear();
            opisField.clear();
            datumZavrsetkaPicker.setValue(null);
            cijenaField.clear();

        } catch (Exception e) {
            statusLabel.setText("Greška: " + e.getMessage());
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
}

