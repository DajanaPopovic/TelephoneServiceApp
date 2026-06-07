package controller;

import dao.OpremaDAO;
import dao.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.*;
import javafx.scene.layout.HBox;

import java.sql.Connection;
import java.util.List;
import java.util.stream.Collectors;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class PretragaOpremeFilterController {

    @FXML private ComboBox<Integer> cbIdOpreme;
    @FXML private ComboBox<String> cbNaziv;
    @FXML private ComboBox<String> cbTip;
    @FXML private ComboBox<String> cbBrend;
    @FXML private ComboBox<String> cbModel;
    @FXML private TextField tfMaxCijena;
    @FXML private TableView<OpremaStanjeDTO> tabelaOpreme;
    @FXML private TableColumn<OpremaStanjeDTO, Integer> colId;
    @FXML private TableColumn<OpremaStanjeDTO, String> colNaziv;
    @FXML private TableColumn<OpremaStanjeDTO, String> colTip;
    @FXML private TableColumn<OpremaStanjeDTO, Double> colCijena;
    @FXML private TableColumn<OpremaStanjeDTO, Double> colKolicina;
    @FXML private TableColumn<OpremaStanjeDTO, String> colModel;
    @FXML private TableColumn<OpremaStanjeDTO, String> colBrend;
    @FXML private TableColumn<OpremaStanjeDTO, Void> colAkcija;

    private OpremaDAO opremaDAO;
    private ObservableList<OpremaStanjeDTO> svaOprema;

    @FXML
    public void initialize() {
        try {
            Connection conn = DBConnection.getConnection();
            opremaDAO = new OpremaDAO(conn);

            svaOprema = FXCollections.observableArrayList(opremaDAO.getStanjeOpreme());
            tabelaOpreme.setItems(svaOprema);

            colId.setCellValueFactory(new PropertyValueFactory<>("idOprema"));
            colNaziv.setCellValueFactory(new PropertyValueFactory<>("naziv"));
            colTip.setCellValueFactory(new PropertyValueFactory<>("tip"));
            colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));
            colKolicina.setCellValueFactory(new PropertyValueFactory<>("kolicina"));
            colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
            colBrend.setCellValueFactory(new PropertyValueFactory<>("brend"));

            popuniFiltere();
            setPromptTextovi();
            dodajAkcijuBrisanjaIAzuriranja();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void popuniFiltere() {
        cbIdOpreme.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getIdOprema).distinct().collect(Collectors.toList())));
        cbNaziv.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getNaziv).distinct().collect(Collectors.toList())));
        cbTip.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getTip).distinct().collect(Collectors.toList())));
        cbBrend.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getBrend).distinct().collect(Collectors.toList())));
        cbModel.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getModel).distinct().collect(Collectors.toList())));
    }

    private void dodajAkcijuBrisanjaIAzuriranja() {
        colAkcija.setCellFactory(col -> new TableCell<>() {
            private final Button btnObrisi = new Button("Obriši");
            private final Button btnAzuriraj = new Button("Ažuriraj");
            private final HBox pane = new HBox(10, btnObrisi, btnAzuriraj);

            {
                pane.setStyle("-fx-alignment: CENTER;");

                btnObrisi.setOnAction(e -> {
                    OpremaStanjeDTO oprema = getTableView().getItems().get(getIndex());
                    try {
                        opremaDAO.obrisiOpremu(oprema.getIdOprema());
                        tabelaOpreme.getItems().remove(oprema);
                    } catch (Exception ex) {
                        ex.printStackTrace();

                    }
                });

                btnAzuriraj.setOnAction(e -> {
                    OpremaStanjeDTO oprema = getTableView().getItems().get(getIndex());
                    otvoriAzuriranjeOpremeDialog(oprema);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(pane);
                }
            }
        });
    }

    @FXML
    private void filtrirajOpremu() {
        List<OpremaStanjeDTO> filtrirana = svaOprema.stream()
                .filter(o -> cbIdOpreme.getValue() == null || o.getIdOprema() == cbIdOpreme.getValue())
                .filter(o -> cbNaziv.getValue() == null || o.getNaziv().equals(cbNaziv.getValue()))
                .filter(o -> cbTip.getValue() == null || o.getTip().equals(cbTip.getValue()))
                .filter(o -> cbBrend.getValue() == null || o.getBrend().equals(cbBrend.getValue()))
                .filter(o -> cbModel.getValue() == null || o.getModel().equals(cbModel.getValue()))
                .filter(o -> {
                    try {
                        String max = tfMaxCijena.getText();
                        return max.isEmpty() || o.getCijena() <= Double.parseDouble(max);
                    } catch (NumberFormatException e) {
                        return true;
                    }
                })
                .collect(Collectors.toList());

        tabelaOpreme.setItems(FXCollections.observableArrayList(filtrirana));
        dodajAkcijuBrisanjaIAzuriranja(); // ponovno postavljanje dugmadi
    }

    @FXML
    private void resetujFilter() {

        tabelaOpreme.setItems(svaOprema);

        cbIdOpreme.getSelectionModel().clearSelection();
        cbIdOpreme.setValue(null);
        cbNaziv.getSelectionModel().clearSelection();
        cbNaziv.setValue(null);
        cbTip.getSelectionModel().clearSelection();
        cbTip.setValue(null);
        cbBrend.getSelectionModel().clearSelection();
        cbBrend.setValue(null);
        cbModel.getSelectionModel().clearSelection();
        cbModel.setValue(null);
        tfMaxCijena.clear();

        cbIdOpreme.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getIdOprema).distinct().collect(Collectors.toList())));
        cbNaziv.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getNaziv).distinct().collect(Collectors.toList())));
        cbTip.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getTip).distinct().collect(Collectors.toList())));
        cbBrend.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getBrend).distinct().collect(Collectors.toList())));
        cbModel.setItems(FXCollections.observableArrayList(
                svaOprema.stream().map(OpremaStanjeDTO::getModel).distinct().collect(Collectors.toList())));

        setPromptTextovi();

        dodajAkcijuBrisanjaIAzuriranja();
    }

    private void setPromptTextovi() {
        cbIdOpreme.setPromptText("ID opreme");
        cbIdOpreme.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "ID opreme" : item.toString());
            }
        });

        cbNaziv.setPromptText("Naziv opreme");
        cbNaziv.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Naziv opreme" : item);
            }
        });

        cbTip.setPromptText("Tip opreme");
        cbTip.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Tip opreme" : item);
            }
        });

        cbBrend.setPromptText("Brend");
        cbBrend.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Brend" : item);
            }
        });

        cbModel.setPromptText("Model");
        cbModel.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Model" : item);
            }
        });
    }

    private void otvoriAzuriranjeOpremeDialog(OpremaStanjeDTO dto) {
        try {
            Oprema oprema = opremaDAO.getOprema(dto.getIdOprema());
            if (oprema == null) {
                System.out.println("Oprema nije pronađena.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AzuriranjeOpreme.fxml"));
            Parent root = loader.load();

            AzuriranjeOpremeController controller = loader.getController();
            controller.setOprema(oprema);

            Stage stage = new Stage();
            stage.setTitle("Ažuriranje opreme");
            stage.setScene(new Scene(root));

            stage.setOnHiding(event -> {
                ucitajOpremu();
            });

            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void ucitajOpremu() {
        try {

            svaOprema = FXCollections.observableArrayList(opremaDAO.getStanjeOpreme());

            tabelaOpreme.setItems(svaOprema);

            popuniFiltere();
            setPromptTextovi();

            dodajAkcijuBrisanjaIAzuriranja();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

