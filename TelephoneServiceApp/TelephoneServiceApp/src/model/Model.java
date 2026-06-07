package model;

public class Model {
    private int idModel;
    private String naziv;
    private double kolicina;

    public Model() {}

    public Model(int idModel, String naziv, double kolicina) {
        this.idModel = idModel;
        this.naziv = naziv;
        this.kolicina = kolicina;
    }

    public int getIdModel() { return idModel; }
    public void setIdModel(int idModel) { this.idModel = idModel; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public double getKolicina() { return kolicina; }
    public void setKolicina(double kolicina) { this.kolicina = kolicina; }

    @Override
    public String toString() {
        return naziv;
    }


}

