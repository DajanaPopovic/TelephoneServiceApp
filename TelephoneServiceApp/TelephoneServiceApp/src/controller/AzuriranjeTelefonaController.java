package controller;

import dao.*;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.*;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import java.util.List;
import java.util.stream.Collectors;
import java.sql.Connection;

public class AzuriranjeTelefonaController {

    @FXML private ComboBox<String> tfBrend;
    @FXML private ComboBox<String> tfModel;
    @FXML private TextField tfSpecifikacije;
    @FXML private TextField tfCijena;

    private BrendDAO brendDAO;
    private ModelDAO modelDAO;
    private TelefonDAO telefonDAO;

    private List<Brend> sviBrendovi;
    private List<Model> sviModeli;
    private Telefon telefon;

    @FXML
    public void initialize() {
        try {
            Connection conn = dao.DBConnection.getConnection();
            telefonDAO = new TelefonDAO(conn);
            brendDAO = new BrendDAO(conn);
            modelDAO = new ModelDAO(conn);

            sviBrendovi = brendDAO.getSviBrendovi();
            sviModeli = modelDAO.getSviModeli();

            tfBrend.setItems(FXCollections.observableArrayList(
                    sviBrendovi.stream().map(Brend::getNaziv).collect(Collectors.toList())
            ));

            tfModel.setItems(FXCollections.observableArrayList(
                    sviModeli.stream().map(Model::getNaziv).collect(Collectors.toList())
            ));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setTelefon(Telefon tel) {
        this.telefon = tel;

        String nazivBrend = sviBrendovi.stream()
                .filter(b -> b.getIdBrend() == tel.getIdBrend())
                .map(Brend::getNaziv)
                .findFirst()
                .orElse("");

        String nazivModel = sviModeli.stream()
                .filter(m -> m.getIdModel() == tel.getIdModel())
                .map(Model::getNaziv)
                .findFirst()
                .orElse("");

        tfBrend.setValue(nazivBrend);
        tfModel.setValue(nazivModel);
        tfSpecifikacije.setText(tel.getSpecifikacije());
        tfCijena.setText(String.valueOf(tel.getCijena()));
    }

    @FXML
    private void sacuvajIzmjene() {
        try {
            telefon.setSpecifikacije(tfSpecifikacije.getText());
            telefon.setCijena(Double.parseDouble(tfCijena.getText()));

            String izabraniBrend = tfBrend.getValue();
            String izabraniModel = tfModel.getValue();

            int idBrend = sviBrendovi.stream()
                    .filter(b -> b.getNaziv().equals(izabraniBrend))
                    .map(Brend::getIdBrend)
                    .findFirst().orElse(-1);

            int idModel = sviModeli.stream()
                    .filter(m -> m.getNaziv().equals(izabraniModel))
                    .map(Model::getIdModel)
                    .findFirst().orElse(-1);

            telefon.setIdBrend(idBrend);
            telefon.setIdModel(idModel);

            telefonDAO.azurirajTelefon(telefon);

            ((Stage) tfBrend.getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
