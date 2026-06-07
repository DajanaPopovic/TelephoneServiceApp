package controller;

import dao.DBConnection;
import dao.PopravkaPrikazOpremaDAO;
import model.PopravkaPrikazOprema;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PopravkeOpremeUTokuController {

    @FXML private TableView<PopravkaPrikazOprema> tabelaPopravkeUToku;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colIdPopravka;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colKupacId;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colZaposleniId;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colOpremaId;
    @FXML private TableColumn<PopravkaPrikazOprema, String> colOpis;
    @FXML private TableColumn<PopravkaPrikazOprema, Double> colCijena;
    @FXML private TableColumn<PopravkaPrikazOprema, java.util.Date> colDatumZavrsetka;

    @FXML
    public void initialize() {
        colIdPopravka.setCellValueFactory(new PropertyValueFactory<>("idPopravka"));
        colKupacId.setCellValueFactory(new PropertyValueFactory<>("kupacId"));
        colZaposleniId.setCellValueFactory(new PropertyValueFactory<>("zaposleniId"));
        colOpremaId.setCellValueFactory(new PropertyValueFactory<>("opremaId"));
        colOpis.setCellValueFactory(new PropertyValueFactory<>("opis"));
        colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));
        colDatumZavrsetka.setCellValueFactory(new PropertyValueFactory<>("datumZavrsetka"));

        try {
            Connection conn = DBConnection.getConnection();
            PopravkaPrikazOpremaDAO dao = new PopravkaPrikazOpremaDAO(conn);
            List<PopravkaPrikazOprema> lista = dao.getPopravkeUToku();
            ObservableList<PopravkaPrikazOprema> observableList = FXCollections.observableArrayList(lista);
            tabelaPopravkeUToku.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
