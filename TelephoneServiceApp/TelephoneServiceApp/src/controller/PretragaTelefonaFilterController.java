package controller;

import dao.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import model.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.stage.Modality;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class PretragaTelefonaFilterController {

    @FXML private ComboBox<Integer> cbIdTelefon;
    @FXML private ComboBox<String> cbBrend;
    @FXML private ComboBox<String> cbModel;
    @FXML private TextField tfMaxCijena;
    @FXML private TableView<TelefonStanjeDTO> tabelaTelefona;
    @FXML private TableColumn<TelefonStanjeDTO, Integer> colId;
    @FXML private TableColumn<TelefonStanjeDTO, String> colBrend;
    @FXML private TableColumn<TelefonStanjeDTO, String> colModel;
    @FXML private TableColumn<TelefonStanjeDTO, String> colSpecifikacije;
    @FXML private TableColumn<TelefonStanjeDTO, Double> colCijena;
    @FXML private TableColumn<TelefonStanjeDTO, Void> colAkcija;

    private TelefonDAO telefonDAO;
    private BrendDAO brendDAO;
    private ModelDAO modelDAO;
    private ObservableList<TelefonStanjeDTO> sviTelefoni;

    @FXML
    public void initialize() {
        try {
            Connection conn = DBConnection.getConnection();
            telefonDAO = new TelefonDAO(conn);
            brendDAO = new BrendDAO(conn);
            modelDAO = new ModelDAO(conn);

            sviTelefoni = FXCollections.observableArrayList(telefonDAO.getStanjeTelefona());
            tabelaTelefona.setItems(sviTelefoni);

            colId.setCellValueFactory(new PropertyValueFactory<>("idTelefon"));
            colBrend.setCellValueFactory(new PropertyValueFactory<>("brend"));
            colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
            colSpecifikacije.setCellValueFactory(new PropertyValueFactory<>("specifikacije"));
            colCijena.setCellValueFactory(new PropertyValueFactory<>("cijena"));

            popuniFiltere();
            setPromptTextovi();
            dodajAkcijuBrisanjaIAzuriranja();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void popuniFiltere() {
        cbIdTelefon.setItems(FXCollections.observableArrayList(
                sviTelefoni.stream().map(TelefonStanjeDTO::getIdTelefon).distinct().collect(Collectors.toList())));
        cbBrend.setItems(FXCollections.observableArrayList(
                sviTelefoni.stream().map(TelefonStanjeDTO::getBrend).distinct().collect(Collectors.toList())));
        cbModel.setItems(FXCollections.observableArrayList(
                sviTelefoni.stream().map(TelefonStanjeDTO::getModel).distinct().collect(Collectors.toList())));
    }

    private void dodajAkcijuBrisanjaIAzuriranja() {
        colAkcija.setCellFactory(col -> new TableCell<>() {
            private final Button btnObrisi = new Button("Obriši");
            private final Button btnAzuriraj = new Button("Ažuriraj");
            private final HBox pane = new HBox(10, btnObrisi, btnAzuriraj);

            {
                pane.setAlignment(Pos.CENTER);

                btnObrisi.setOnAction(e -> {
                    TelefonStanjeDTO tel = getTableView().getItems().get(getIndex());
                    try {
                        if (telefonDAO.obrisiTelefon(tel.getIdTelefon())) {
                            tabelaTelefona.getItems().remove(tel);
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                });

                btnAzuriraj.setOnAction(e -> {
                    TelefonStanjeDTO dto = getTableView().getItems().get(getIndex());
                    otvoriAzuriranjeTelefonaDialog(dto);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void otvoriAzuriranjeTelefonaDialog(TelefonStanjeDTO dto) {
        try {
            Telefon telefon = telefonDAO.getTelefon(dto.getIdTelefon());
            if (telefon == null) {
                System.out.println("Telefon nije pronađen.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AzuriranjeTelefona.fxml"));
            Parent root = loader.load();

            AzuriranjeTelefonaController controller = loader.getController();
            controller.setTelefon(telefon);

            Stage stage = new Stage();
            stage.setTitle("Ažuriranje telefona");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);

            stage.setOnHiding(event -> {
                ucitajTelefone();
            });

            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void ucitajTelefone() {
        try {
            sviTelefoni = FXCollections.observableArrayList(telefonDAO.getStanjeTelefona());
            tabelaTelefona.setItems(sviTelefoni);
            popuniFiltere();
            dodajAkcijuBrisanjaIAzuriranja();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void filtrirajTelefone() {
        List<TelefonStanjeDTO> filtrirani = sviTelefoni.stream()
                .filter(t -> cbIdTelefon.getValue() == null || t.getIdTelefon() == cbIdTelefon.getValue())
                .filter(t -> cbBrend.getValue() == null || t.getBrend().equals(cbBrend.getValue()))
                .filter(t -> cbModel.getValue() == null || t.getModel().equals(cbModel.getValue()))
                .filter(t -> {
                    try {
                        String max = tfMaxCijena.getText();
                        return max.isEmpty() || t.getCijena() <= Double.parseDouble(max);
                    } catch (NumberFormatException e) {
                        return true;
                    }
                })
                .collect(Collectors.toList());

        tabelaTelefona.setItems(FXCollections.observableArrayList(filtrirani));
        dodajAkcijuBrisanjaIAzuriranja();
    }

    @FXML
    private void resetujFilter() {
        tabelaTelefona.setItems(sviTelefoni);

        cbIdTelefon.getSelectionModel().clearSelection();
        cbIdTelefon.setValue(null);
        cbBrend.getSelectionModel().clearSelection();
        cbBrend.setValue(null);
        cbModel.getSelectionModel().clearSelection();
        cbModel.setValue(null);
        tfMaxCijena.clear();

        popuniFiltere();
        setPromptTextovi();
        dodajAkcijuBrisanjaIAzuriranja();
    }

    private void setPromptTextovi() {
        cbIdTelefon.setPromptText("ID telefona");
        cbIdTelefon.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "ID telefona" : item.toString());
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


}

