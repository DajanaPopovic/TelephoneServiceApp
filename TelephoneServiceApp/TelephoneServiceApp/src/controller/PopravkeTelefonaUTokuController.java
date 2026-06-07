package controller;

import dao.DBConnection;
import dao.PopravkaPrikazTelefoniDAO;
import model.PopravkaPrikazTelefoni;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PopravkeTelefonaUTokuController {

    @FXML private TableView<PopravkaPrikazTelefoni> tabelaPopravkeUToku;
    @FXML private TableColumn<PopravkaPrikazTelefoni, Integer> colIdPopravka;
    @FXML private TableColumn<PopravkaPrikazTelefoni, Integer> colKupacId;
    @FXML private TableColumn<PopravkaPrikazTelefoni, Integer> colZaposleniId;
    @FXML private TableColumn<PopravkaPrikazTelefoni, Integer> colTelefonId;
    @FXML private TableColumn<PopravkaPrikazTelefoni, String> colOpis;
    @FXML private TableColumn<PopravkaPrikazTelefoni, Double> colCijena;
    @FXML private TableColumn<PopravkaPrikazTelefoni, java.util.Date> colDatumZavrsetka;

    @FXML
    public void initialize() {
        colIdPopravka.setCellValueFactory(new PropertyValueFactory<>("idPopravka"));
        colKupacId.setCellValueFactory(new PropertyValueFactory<>("kupacId"));
        colZaposleniId.setCellValueFactory(new PropertyValueFactory<>("zaposleniId"));
        colTelefonId.setCellValueFactory(new PropertyValueFactory<>("telefonId"));
        colOpis.setCellValueFactory(new PropertyValueFactory<>("opis"));
        colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        colDatumZavrsetka.setCellValueFactory(new PropertyValueFactory<>("datumZavrsetka"));

        try {
            Connection conn = DBConnection.getConnection();
            PopravkaPrikazTelefoniDAO dao = new PopravkaPrikazTelefoniDAO(conn);
            List<PopravkaPrikazTelefoni> lista = dao.getPopravkeUToku();
            ObservableList<PopravkaPrikazTelefoni> observableList = FXCollections.observableArrayList(lista);
            tabelaPopravkeUToku.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
