package controller;

import dao.OpremaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Oprema;
import java.sql.Connection;

public class AzuriranjeOpremeController {

    @FXML private TextField tfIdOprema;
    @FXML private TextField tfNaziv;
    @FXML private TextField tfCijena;
    @FXML private TextField tfTip;
    @FXML private TextField tfIdTelefon;
    @FXML private TextField tfIdBrend;
    @FXML private TextField tfIdModel;
    @FXML private Button btnSacuvaj;
    @FXML private Button btnOtkazi;

    private OpremaDAO opremaDAO;
    private Oprema oprema;

    public void setOprema(Oprema oprema) {
        this.oprema = oprema;
        popuniPolja();
    }

    @FXML
    public void initialize() {
        try {
            Connection conn = dao.DBConnection.getConnection();
            opremaDAO = new OpremaDAO(conn);
        } catch (Exception e) {
            e.printStackTrace();
        }
        tfIdOprema.setDisable(true);
    }

    private void popuniPolja() {
        if (oprema != null) {
            tfIdOprema.setText(String.valueOf(oprema.getIdOprema()));
            tfNaziv.setText(oprema.getNaziv());
            tfCijena.setText(String.valueOf(oprema.getCijena()));
            tfTip.setText(oprema.getTip());
            tfIdTelefon.setText(String.valueOf(oprema.getIdTelefon()));
            tfIdBrend.setText(String.valueOf(oprema.getIdBrend()));
            tfIdModel.setText(String.valueOf(oprema.getIdModel()));
        }
    }

    @FXML
    private void sacuvajIzmene() {
        try {

            if (tfNaziv.getText().isEmpty() || tfCijena.getText().isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Greška", "Naziv i cena su obavezni.");
                return;
            }

            double cijena = Double.parseDouble(tfCijena.getText());

            oprema.setNaziv(tfNaziv.getText());
            oprema.setCijena(cijena);
            oprema.setTip(tfTip.getText());

            oprema.setIdTelefon(parseIntOrZero(tfIdTelefon.getText()));
            oprema.setIdBrend(parseIntOrZero(tfIdBrend.getText()));
            oprema.setIdModel(parseIntOrZero(tfIdModel.getText()));

            opremaDAO.azurirajOpremu(oprema);

            showAlert(Alert.AlertType.INFORMATION, "Uspeh", "Podaci o opremi su uspešno ažurirani.");

            Stage stage = (Stage) btnSacuvaj.getScene().getWindow();
            stage.close();

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Greška", "Cena mora biti broj.");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Greška", "Došlo je do greške prilikom čuvanja.");
        }
    }

    private int parseIntOrZero(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @FXML
    private void otkazi() {
        Stage stage = (Stage) btnOtkazi.getScene().getWindow();
        stage.close();
    }

    private void showAlert(Alert.AlertType tip, String naslov, String poruka) {
        Alert alert = new Alert(tip);
        alert.setTitle(naslov);
        alert.setHeaderText(null);
        alert.setContentText(poruka);
        alert.showAndWait();
    }
}
