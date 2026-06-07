package model;

public class Oprema {
    private int idOprema;
    private String naziv;
    private double cijena;
    private String tip;
    private int idTelefon;
    private int idBrend;
    private int idModel;

    public Oprema() {}

    public Oprema(int idOprema, String naziv, double cijena, String tip, int idTelefon, int idBrend, int idModel) {
        this.idOprema = idOprema;
        this.naziv = naziv;
        this.cijena = cijena;
        this.tip = tip;
        this.idTelefon = idTelefon;
        this.idBrend = idBrend;
        this.idModel = idModel;
    }

    public int getIdOprema() { return idOprema; }
    public void setIdOprema(int idOprema) { this.idOprema = idOprema; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }

    public int getIdTelefon() { return idTelefon; }
    public void setIdTelefon(int idTelefon) { this.idTelefon = idTelefon; }

    public int getIdBrend() { return idBrend; }
    public void setIdBrend(int idBrend) { this.idBrend = idBrend; }

    public int getIdModel() { return idModel; }
    public void setIdModel(int idModel) { this.idModel = idModel; }

    @Override
    public String toString() {
        return "Oprema{" +
                "idOprema=" + idOprema +
                ", naziv='" + naziv + '\'' +
                ", cijena=" + cijena +
                ", tip='" + tip + '\'' +
                ", idTelefon=" + idTelefon +
                ", idBrend=" + idBrend +
                ", idModel=" + idModel +
                '}';
    }

}

