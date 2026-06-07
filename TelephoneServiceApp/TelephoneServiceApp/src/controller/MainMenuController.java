package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.net.URL;

public class MainMenuController {

    @FXML private Button btnPretragaTelefonaFilter;
    @FXML private Button btnStanjeTelefona;
    @FXML private Button btnPretragaOpremeFilter;
    @FXML private Button btnStanjeOpreme;
    @FXML private Button btnDodajTelefon;
    @FXML private Button btnDodajOprema;
    @FXML private Button btnZavrsenePopravke;
    @FXML private Button btnPopravkeUToku;
    @FXML private Button btnUnosServisnogNaloga;
    @FXML private Button btnZavrsenePopravkeOprema;
    @FXML private Button btnPopravkeUTokuOprema;
    @FXML private Button btnUnosServisnogNalogaOprema;
    @FXML private Button btnPregledRacuna;
    @FXML private Button btnKreirajRacun;


    @FXML
    public void initialize() {

        btnPretragaTelefonaFilter.setOnAction(e -> otvoriEkran("/view/PretragaTelefonaFilterView.fxml"));
        btnStanjeTelefona.setOnAction(e -> otvoriEkran("/view/StanjeTelefonaView.fxml"));
        btnPretragaOpremeFilter.setOnAction(e -> otvoriEkran("/view/PretragaOpremeFilter.fxml"));
        btnStanjeOpreme.setOnAction(e -> otvoriEkran("/view/StanjeOpremeView.fxml"));
        btnDodajTelefon.setOnAction(e -> otvoriEkran("/view/DodajTelefon.fxml"));
        btnDodajOprema.setOnAction(e -> otvoriEkran("/view/DodajOpremu.fxml"));
        btnZavrsenePopravke.setOnAction(e -> otvoriEkran("/view/ZavrsenePopravkeTelefona.fxml"));
        btnPopravkeUToku.setOnAction(e -> otvoriEkran("/view/PopravkeTelefonaUToku.fxml"));
        btnUnosServisnogNaloga.setOnAction(e -> otvoriEkran("/view/UnosServisnogNalogaTelefona.fxml"));
        btnZavrsenePopravkeOprema.setOnAction(e -> otvoriEkran("/view/ZavrsenePopravkeOprema.fxml"));
        btnPopravkeUTokuOprema.setOnAction(e -> otvoriEkran("/view/PopravkeOpremeUToku.fxml"));
        btnUnosServisnogNalogaOprema.setOnAction(e -> otvoriEkran("/view/UnosServisnogNalogaOprema.fxml"));
        btnPregledRacuna.setOnAction(e -> otvoriEkran("/view/PregledRacuna.fxml"));
        btnKreirajRacun.setOnAction(e -> otvoriEkran("/view/KreiranjeRacuna.fxml"));
    }

    private void showMessage(String poruka) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Akcija");
        alert.setHeaderText(null);
        alert.setContentText("Kliknuto: " + poruka);
        alert.showAndWait();
    }

    private void otvoriEkran(String fxmlPath) {
        try {
            URL resource = getClass().getResource(fxmlPath);
            if (resource == null) {
                showMessage("FXML fajl nije pronađen: " + fxmlPath);
                return;
            }
            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = new Stage();

            String title = switch (fxmlPath) {

                case "/view/PretragaTelefonaFilterView.fxml" -> "Pretraga telefona ";
                case "/view/PretragaOpremeFilter.fxml" -> "Pretraga opreme";
                case "/view/UnosServisnogNalogaTelefona.fxml" -> "Unos servisnog naloga";
                case "/view/PopravkeTelefonaUToku.fxml" -> "Popravke u toku";
                case "/view/ZavrsenePopravkeTelefona.fxml" -> "Završene popravke";

                default -> "Aplikacija";
            };
            stage.setTitle(title);

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Greška pri otvaranju prozora: " + e.getMessage());
        }
    }
}

