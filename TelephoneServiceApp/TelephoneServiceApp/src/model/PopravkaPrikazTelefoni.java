package model;

import java.util.Date;

public class PopravkaPrikazTelefoni {
    private int idPopravka;
    private int kupacId;
    private int zaposleniId;
    private int telefonId;
    private String opis;
    private Date datumZavrsetka;
    private double cijena;

    public PopravkaPrikazTelefoni(int idPopravka, int kupacId, int zaposleniId, int telefonId, String opis, Date datumZavrsetka, double cijena) {
        this.idPopravka = idPopravka;
        this.kupacId = kupacId;
        this.zaposleniId = zaposleniId;
        this.telefonId = telefonId;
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

    public int getTelefonId() { return telefonId; }
    public void setTelefonId(int telefonId) { this.telefonId = telefonId; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Date getDatumZavrsetka() { return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka) { this.datumZavrsetka = datumZavrsetka; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }
}

