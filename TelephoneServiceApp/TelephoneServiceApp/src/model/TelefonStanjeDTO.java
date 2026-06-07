package model;

public class TelefonStanjeDTO {
    private int idTelefon;
    private String model;
    private String brend;
    private String specifikacije;
    private double cijena;
    private double kolicina;

    public TelefonStanjeDTO() {}

    public TelefonStanjeDTO(int idTelefon, String model, String brend, String specifikacije, double cijena, double kolicina) {
        this.idTelefon = idTelefon;
        this.model = model;
        this.brend = brend;
        this.specifikacije=specifikacije;
        this.cijena = cijena;
        this.kolicina = kolicina;
    }

    public int getIdTelefon() {
        return idTelefon;
    }

    public void setIdTelefon(int idTelefon) {
        this.idTelefon = idTelefon;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrend() {
        return brend;
    }

    public void setBrend(String brend) {
        this.brend = brend;
    }

    public String getSpecifikacije() {
        return this.specifikacije;
    }

    public double getCijena() {
        return cijena;
    }

    public void setCijena(double cijena) {
        this.cijena = cijena;
    }

    public double getKolicina() {
        return kolicina;
    }

    public void setKolicina(double kolicina) {
        this.kolicina = kolicina;
    }
}
