package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import dao.ZaposleniDAO;
import model.Zaposleni;
import dao.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;


public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    private ZaposleniDAO zaposleniDAO;

    public void initialize() {
        Connection conn = DBConnection.getConnection();
        zaposleniDAO = new ZaposleniDAO(conn);
    }

    @FXML
    private void handleLogin() throws SQLException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        Zaposleni korisnik = zaposleniDAO.getZaposleniByUsernameAndPassword(username, password);

        if (korisnik != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MainMenu.fxml"));
                Parent root = loader.load();
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
                errorLabel.setText("Greška pri otvaranju menija.");
            }
        } else {
            errorLabel.setText("Neispravno korisničko ime ili lozinka.");
        }
    }
}