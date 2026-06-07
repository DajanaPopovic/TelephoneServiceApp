package controller;

import dao.DBConnection;
import dao.TelefonDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Telefon;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DodajTelefonController {

    @FXML private TextField tfCijena;
    @FXML private TextField tfSpecifikacije;
    @FXML private ComboBox<String> cbBrend;
    @FXML private ComboBox<String> cbModel;
    @FXML private Label lblStatus;

    private Connection conn;
    private TelefonDAO telefonDAO;

    @FXML
    public void initialize() {
        try {
            conn = DBConnection.getConnection();
            telefonDAO = new TelefonDAO(conn);

            List<String> brendovi = telefonDAO.getNaziviBrendova();
            List<String> modeli = telefonDAO.getNaziviModela();

            cbBrend.setItems(FXCollections.observableArrayList(brendovi));
            cbModel.setItems(FXCollections.observableArrayList(modeli));
        } catch (SQLException e) {
            lblStatus.setText("Greška pri konekciji s bazom.");
            e.printStackTrace();
        }
    }

    @FXML
    private void dodajTelefon() {
        try {
            double cijena = Double.parseDouble(tfCijena.getText());
            String specifikacije = tfSpecifikacije.getText();
            String nazivBrenda = cbBrend.getValue();
            String nazivModela = cbModel.getValue();

            if (nazivBrenda == null || nazivModela == null) {
                lblStatus.setText("Izaberite brend i model.");
                return;
            }

            int idBrend = telefonDAO.getIdBrendaPoNazivu(nazivBrenda);
            int idModel = telefonDAO.getIdModelaPoNazivu(nazivModela);

            Telefon telefon = new Telefon(0, cijena, specifikacije, idBrend, idModel);
            telefonDAO.dodajTelefon(telefon);

            lblStatus.setText("Telefon uspješno dodat!");
        } catch (NumberFormatException e) {
            lblStatus.setText("Cijena mora biti broj.");
        } catch (SQLException e) {
            lblStatus.setText("Greška pri dodavanju telefona.");
            e.printStackTrace();
        }
    }
}

