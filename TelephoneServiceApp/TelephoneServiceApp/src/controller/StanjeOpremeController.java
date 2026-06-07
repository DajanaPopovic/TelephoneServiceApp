package controller;

import dao.DBConnection;
import dao.OpremaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.OpremaStanjeDTO;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StanjeOpremeController {

    @FXML private TableView<OpremaStanjeDTO> tabelaOpreme;
    @FXML private TableColumn<OpremaStanjeDTO, Integer> colIdOprema;
    @FXML private TableColumn<OpremaStanjeDTO, String> nazivCol;
    @FXML private TableColumn<OpremaStanjeDTO, String> tipCol;
    @FXML private TableColumn<OpremaStanjeDTO, String> modelCol;
    @FXML private TableColumn<OpremaStanjeDTO, String> brendCol;
    @FXML private TableColumn<OpremaStanjeDTO, Double> cijenaCol;
    @FXML private TableColumn<OpremaStanjeDTO, Double> kolicinaCol;

    @FXML
    public void initialize() {
        colIdOprema.setCellValueFactory(new PropertyValueFactory<>("idOprema"));
        nazivCol.setCellValueFactory(new PropertyValueFactory<>("naziv"));
        tipCol.setCellValueFactory(new PropertyValueFactory<>("tip"));
        modelCol.setCellValueFactory(new PropertyValueFactory<>("model"));
        brendCol.setCellValueFactory(new PropertyValueFactory<>("brend"));
        cijenaCol.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        kolicinaCol.setCellValueFactory(new PropertyValueFactory<>("kolicina"));

        try {
            Connection conn = DBConnection.getConnection();
            OpremaDAO opremaDAO = new OpremaDAO(conn);
            List<OpremaStanjeDTO> stanje = opremaDAO.getStanjeOpreme();
            ObservableList<OpremaStanjeDTO> data = FXCollections.observableArrayList(stanje);
            tabelaOpreme.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}



