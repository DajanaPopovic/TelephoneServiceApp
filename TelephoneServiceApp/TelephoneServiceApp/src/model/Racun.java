package model;

import java.util.Date;

public class Racun {
    private int idRacun;
    private double iznos;
    private Date datumPlacanja;
    private String nacinPlacanja;
    private int kupacId;
    private int zaposleniId;

    public Racun() {}

    public Racun(int idRacun, double iznos, Date datumPlacanja, String nacinPlacanja, int kupacId, int zaposleniId) {
        this.idRacun = idRacun;
        this.iznos = iznos;
        this.datumPlacanja = datumPlacanja;
        this.nacinPlacanja = nacinPlacanja;
        this.kupacId = kupacId;
        this.zaposleniId = zaposleniId;
    }

    public int getIdRacun() { return idRacun; }
    public void setIdRacun(int idRacun) { this.idRacun = idRacun; }

    public double getIznos() { return iznos; }
    public void setIznos(double iznos) { this.iznos = iznos; }

    public Date getDatumPlacanja() { return datumPlacanja; }
    public void setDatumPlacanja(Date datumPlacanja) { this.datumPlacanja = datumPlacanja; }

    public String getNacinPlacanja() { return nacinPlacanja; }
    public void setNacinPlacanja(String nacinPlacanja) { this.nacinPlacanja = nacinPlacanja; }

    public int getKupacId() { return kupacId; }
    public void setKupacId(int kupacId) { this.kupacId = kupacId; }

    public int getZaposleniId() { return zaposleniId; }
    public void setZaposleniId(int zaposleniId) { this.zaposleniId = zaposleniId; }

    @Override
    public String toString() {
        return "Racun{" +
                "idRacun=" + idRacun +
                ", iznos=" + iznos +
                ", datumPlacanja=" + datumPlacanja +
                ", nacinPlacanja='" + nacinPlacanja + '\'' +
                ", kupacId=" + kupacId +
                ", zaposleniId=" + zaposleniId +
                '}';
    }

}

