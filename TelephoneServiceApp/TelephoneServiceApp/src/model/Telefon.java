package model;

public class Telefon {
    private int idTelefon;
    private double cijena;
    private String specifikacije;
    private int idBrend;
    private int idModel;

    public Telefon() {}

    public Telefon(int idTelefon, double cijena, String specifikacije, int idBrend, int idModel) {
        this.idTelefon = idTelefon;
        this.cijena = cijena;
        this.specifikacije = specifikacije;
        this.idBrend = idBrend;
        this.idModel = idModel;
    }

    public int getIdTelefon() { return idTelefon; }
    public void setIdTelefon(int idTelefon) { this.idTelefon = idTelefon; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }

    public String getSpecifikacije() { return specifikacije; }
    public void setSpecifikacije(String specifikacije) { this.specifikacije = specifikacije; }

    public int getIdBrend() { return idBrend; }
    public void setIdBrend(int idBrend) { this.idBrend = idBrend; }

    public int getIdModel() { return idModel; }
    public void setIdModel(int idModel) { this.idModel = idModel; }

    @Override
    public String toString() {
        return "Telefon ID: " + idTelefon + ", Spec: " + specifikacije;
    }


}

