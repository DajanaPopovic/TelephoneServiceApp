package model;

import java.util.Date;

public class OpremaHasPopravka {
    private int popravkaId;
    private int opremaId;
    private String opis;
    private Date datumZavrsetka;
    private double cijena;

    public OpremaHasPopravka() {}

    public OpremaHasPopravka(int popravkaId, int opremaId, String opis, Date datumZavrsetka, double cijena) {
        this.popravkaId = popravkaId;
        this.opremaId = opremaId;
        this.opis = opis;
        this.datumZavrsetka = datumZavrsetka;
        this.cijena = cijena;
    }

    public int getPopravkaId() { return popravkaId; }
    public void setPopravkaId(int popravkaId) { this.popravkaId = popravkaId; }

    public int getOpremaId() { return opremaId; }
    public void setOpremaId(int opremaId) { this.opremaId = opremaId; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Date getDatumZavrsetka() { return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka) { this.datumZavrsetka = datumZavrsetka; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }

    @Override
    public String toString() {
        return "OpremaHasPopravka{" +
                "popravkaId=" + popravkaId +
                ", opremaId=" + opremaId +
                ", opis='" + opis + '\'' +
                ", datumZavrsetka=" + datumZavrsetka +
                ", cijena=" + cijena +
                '}';
    }

}

