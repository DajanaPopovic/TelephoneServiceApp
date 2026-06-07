package model;

public class OpremaStanjeDTO {
    private int idOprema;
    private String naziv;
    private String tip;
    private String model;
    private String brend;
    private double cijena;
    private double kolicina;

    public OpremaStanjeDTO(){}

    public OpremaStanjeDTO(int idOprema, String naziv, String tip, String model, String brend, double cijena, double kolicina) {
        this.idOprema = idOprema;
        this.naziv = naziv;
        this.tip = tip;
        this.model=model;
        this.brend=brend;
        this.cijena = cijena;
        this.kolicina = kolicina;
    }

    public int getIdOprema() {return idOprema;}
    public void setIdOprema(int idOprema){this.idOprema=idOprema;}

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getTip() { return tip; }
    public void setTip(String tip) { this.tip = tip; }

    public String getModel() {return model;}
    public void setModel(String model) {this.model = model;}

    public String getBrend() {return brend;}
    public void setBrend(String brend) {this.brend = brend;}

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }

    public double getKolicina() { return kolicina; }
    public void setKolicina(double kolicina) { this.kolicina = kolicina; }
}

