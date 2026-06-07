package model;

import java.util.Date;

public class PopravkaPrikazOprema {
    private int idPopravka;
    private int kupacId;
    private int zaposleniId;
    private int opremaId;
    private String opis;
    private Date datumZavrsetka;
    private double cijena;

    public PopravkaPrikazOprema(int idPopravka, int kupacId, int zaposleniId, int opremaId, String opis, Date datumZavrsetka, double cijena) {
        this.idPopravka = idPopravka;
        this.kupacId = kupacId;
        this.zaposleniId = zaposleniId;
        this.opremaId = opremaId;
        this.opis = opis;
        this.datumZavrsetka = datumZavrsetka;
        this.cijena = cijena;
    }

    public int getIdPopravka() { return idPopravka; }
    public void setIdPopravka(int idPopravka) { this.idPopravka = idPopravka; }

    public int getKupacId() { return kupacId; }
    public void setKupacId(int kupacId) { this.kupacId = kupacId; }

    public int getZaposleniId() { return zaposleniId; }
    public void setZaposleniId(int zaposleniId) { this.zaposleniId = zaposleniId; }

    public int getOpremaId() { return opremaId; }
    public void setOprmaId(int opremaId) { this.opremaId = opremaId; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Date getDatumZavrsetka() { return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka) { this.datumZavrsetka = datumZavrsetka; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }
}
