package model;

public class TelefonDTO {
    private int idTelefon;
    private String modelNaziv;
    private String brendNaziv;

    public TelefonDTO(int idTelefon, String modelNaziv, String brendNaziv) {
        this.idTelefon = idTelefon;
        this.modelNaziv = modelNaziv;
        this.brendNaziv = brendNaziv;
    }

    public int getIdTelefon() {
        return idTelefon;
    }

    public String getModelNaziv() {
        return modelNaziv;
    }

    public String getBrendNaziv() {
        return brendNaziv;
    }

    @Override
    public String toString() {
        return idTelefon + " - " + modelNaziv + " - " + brendNaziv;
    }
}

