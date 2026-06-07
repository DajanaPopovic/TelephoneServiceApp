package model;

public class Popravka {
    private int idPopravka;
    private int kupacId;
    private int zaposleniId;

    public Popravka() {}

    public Popravka(int idPopravka, int kupacId, int zaposleniId) {
        this.idPopravka = idPopravka;
        this.kupacId = kupacId;
        this.zaposleniId = zaposleniId;
    }

    public int getIdPopravka() {
        return idPopravka;
    }

    public void setIdPopravka(int idPopravka) {
        this.idPopravka = idPopravka;
    }

    public int getKupacId() {
        return kupacId;
    }

    public void setKupacId(int kupacId) {
        this.kupacId = kupacId;
    }

    public int getZaposleniId() {
        return zaposleniId;
    }

    public void setZaposleniId(int zaposleniId) {
        this.zaposleniId = zaposleniId;
    }

    @Override
    public String toString() {
        return "Popravka{" +
                "idPopravka=" + idPopravka +
                ", kupacId=" + kupacId +
                ", zaposleniId=" + zaposleniId +
                '}';
    }
}

