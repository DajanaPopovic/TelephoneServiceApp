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

public class ZavrsenePopravkeOpremaController {

    @FXML
    private TableView<PopravkaPrikazOprema> tabelaZavrsenePopravkeOprema;

    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colIdPopravka;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colKupacId;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colZaposleniId;
    @FXML private TableColumn<PopravkaPrikazOprema, Integer> colOpremaId;
    @FXML private TableColumn<PopravkaPrikazOprema, String> colOpis;
    @FXML private TableColumn<PopravkaPrikazOprema, java.util.Date> colDatumZavrsetka;
    @FXML private TableColumn<PopravkaPrikazOprema, Double> colCijena;

    @FXML
    public void initialize() {
        colIdPopravka.setCellValueFactory(new PropertyValueFactory<>("idPopravka"));
        colKupacId.setCellValueFactory(new PropertyValueFactory<>("kupacId"));
        colZaposleniId.setCellValueFactory(new PropertyValueFactory<>("zaposleniId"));
        colOpremaId.setCellValueFactory(new PropertyValueFactory<>("opremaId"));
        colOpis.setCellValueFactory(new PropertyValueFactory<>("opis"));
        colDatumZavrsetka.setCellValueFactory(new PropertyValueFactory<>("datumZavrsetka"));
        colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));

        try {
            Connection conn = DBConnection.getConnection();
            PopravkaPrikazOpremaDAO dao = new PopravkaPrikazOpremaDAO(conn);

            List<PopravkaPrikazOprema> lista = dao.getZavrsenePopravke();
            ObservableList<PopravkaPrikazOprema> observableList = FXCollections.observableArrayList(lista);
            tabelaZavrsenePopravkeOprema.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

