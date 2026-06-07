package controller;

import dao.DBConnection;
import dao.TelefonDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.TelefonStanjeDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class
StanjeTelefonaController {

    @FXML private TableView<TelefonStanjeDTO> tabelaTelefona;
    @FXML private TableColumn<TelefonStanjeDTO, Integer> colIdTelefon;
    @FXML private TableColumn<TelefonStanjeDTO, String> colModel;
    @FXML private TableColumn<TelefonStanjeDTO, String> colBrend;
    @FXML private TableColumn<TelefonStanjeDTO, Double> colCijena;
    @FXML private TableColumn<TelefonStanjeDTO, Double> colKolicina;

    @FXML
    public void initialize() {
        colIdTelefon.setCellValueFactory(new PropertyValueFactory<>("idTelefon"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
        colBrend.setCellValueFactory(new PropertyValueFactory<>("brend"));
        colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        colKolicina.setCellValueFactory(new PropertyValueFactory<>("kolicina"));

        try {
            Connection conn = DBConnection.getConnection();
            TelefonDAO telefonDAO = new TelefonDAO(conn);
            List<TelefonStanjeDTO> stanje = telefonDAO.getStanjeTelefona();
            ObservableList<TelefonStanjeDTO> data = FXCollections.observableArrayList(stanje);
            tabelaTelefona.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
