package model;

public class Brend {
    private int idBrend;
    private String naziv;
    private String zemljaPorijekla;
    private String godinaOsnivanja;

    public Brend() {}

    public Brend(int idBrend, String naziv, String zemljaPorijekla, String godinaOsnivanja) {
        this.idBrend = idBrend;
        this.naziv = naziv;
        this.zemljaPorijekla = zemljaPorijekla;
        this.godinaOsnivanja = godinaOsnivanja;
    }

    public int getIdBrend() { return idBrend; }
    public void setIdBrend(int idBrend) { this.idBrend = idBrend; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getZemljaPorijekla() { return zemljaPorijekla; }
    public void setZemljaPorijekla(String zemljaPorijekla) { this.zemljaPorijekla = zemljaPorijekla; }

    public String getGodinaOsnivanja() { return godinaOsnivanja; }
    public void setGodinaOsnivanja(String godinaOsnivanja) { this.godinaOsnivanja = godinaOsnivanja; }

    @Override
    public String toString() {
        return naziv;
    }
}

