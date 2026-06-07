package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.*;
import dao.*;
import java.sql.Connection;

public class DodajOpremuController {

    @FXML private TextField tfNaziv;
    @FXML private TextField tfCijena;
    @FXML private TextField tfTip;
    @FXML private ComboBox<TelefonDTO> cbTelefon;
    @FXML private ComboBox<Brend> cbBrend;
    @FXML private ComboBox<Model> cbModel;
    @FXML private Label lblStatus;

    private TelefonDAO telefonDAO;
    private BrendDAO brendDAO;
    private ModelDAO modelDAO;
    private OpremaDAO opremaDAO;

    @FXML
    public void initialize() {
        try {
            Connection connection = DBConnection.getConnection();

            telefonDAO = new TelefonDAO(connection);
            brendDAO = new BrendDAO(connection);
            modelDAO = new ModelDAO(connection);
            opremaDAO = new OpremaDAO(connection);

            ObservableList<TelefonDTO> telefoni = FXCollections.observableArrayList(telefonDAO.getTelefoniDTO());
            ObservableList<Brend> brendovi = FXCollections.observableArrayList(brendDAO.getSviBrendovi());
            ObservableList<Model> modeli = FXCollections.observableArrayList(modelDAO.getSviModeli());

            cbTelefon.setItems(telefoni);
            cbBrend.setItems(brendovi);
            cbModel.setItems(modeli);

        } catch (Exception e) {
            e.printStackTrace();
            lblStatus.setText("Greška pri učitavanju podataka.");
        }
    }

    @FXML
    private void dodajOprema() {
        try {
            String naziv = tfNaziv.getText();
            String tip = tfTip.getText();
            double cijena = Double.parseDouble(tfCijena.getText());

            TelefonDTO izabraniTelefon = cbTelefon.getSelectionModel().getSelectedItem();
            Brend izabraniBrend = cbBrend.getSelectionModel().getSelectedItem();
            Model izabraniModel = cbModel.getSelectionModel().getSelectedItem();

            if (izabraniTelefon == null || izabraniBrend == null || izabraniModel == null) {
                lblStatus.setText("Morate izabrati telefon, brend i model!");
                return;
            }

            int idTelefon = izabraniTelefon.getIdTelefon();
            int idBrend = izabraniBrend.getIdBrend();
            int idModel = izabraniModel.getIdModel();

            Oprema oprema = new Oprema(0, naziv, cijena, tip, idTelefon, idBrend, idModel);

            boolean uspjeh = opremaDAO.dodajOpremu(oprema);

            if (uspjeh) {
                lblStatus.setText("Oprema uspješno dodata!");
                clearFields();
            } else {
                lblStatus.setText("Greška pri dodavanju opreme.");
            }

        } catch (NumberFormatException e) {
            lblStatus.setText("Unesite validnu cijenu!");
        } catch (Exception e) {
            lblStatus.setText("Greška prilikom dodavanja opreme.");
            e.printStackTrace();
        }
    }

    private void clearFields() {
        tfNaziv.clear();
        tfCijena.clear();
        tfTip.clear();
        cbTelefon.getSelectionModel().clearSelection();
        cbBrend.getSelectionModel().clearSelection();
        cbModel.getSelectionModel().clearSelection();
    }
}


