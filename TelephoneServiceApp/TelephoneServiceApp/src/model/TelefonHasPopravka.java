package model;

import java.util.Date;

public class TelefonHasPopravka {
    private int telefonId;
    private int popravkaId;
    private String opis;
    private Date datumZavrsetka;
    private double cijena;

    public TelefonHasPopravka() {}

    public TelefonHasPopravka(int telefonId, int popravkaId, String opis, Date datumZavrsetka, double cijena) {
        this.telefonId = telefonId;
        this.popravkaId = popravkaId;
        this.opis = opis;
        this.datumZavrsetka = datumZavrsetka;
        this.cijena = cijena;
    }

    public int getTelefonId() { return telefonId; }
    public void setTelefonId(int telefonId) { this.telefonId = telefonId; }

    public int getPopravkaId() { return popravkaId; }
    public void setPopravkaId(int popravkaId) { this.popravkaId = popravkaId; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public Date getDatumZavrsetka() { return datumZavrsetka; }
    public void setDatumZavrsetka(Date datumZavrsetka) { this.datumZavrsetka = datumZavrsetka; }

    public double getCijena() { return cijena; }
    public void setCijena(double cijena) { this.cijena = cijena; }

    @Override
    public String toString() {
        return "TelefonHasPopravka{" +
                "telefonId=" + telefonId +
                ", popravkaId=" + popravkaId +
                ", opis='" + opis + '\'' +
                ", datumZavrsetka=" + datumZavrsetka +
                ", cijena=" + cijena +
                '}';
    }

}

