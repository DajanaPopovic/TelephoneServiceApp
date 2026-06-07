package model;

public class Zaposleni extends Korisnik {
    private double plata;
    private String korisnickoIme;
    private String lozinka;

    public Zaposleni() {}

    public Zaposleni(int idKorisnik, String ime, String prezime, double plata, String korisnickoIme, String lozinka) {
        super(idKorisnik, ime, prezime);
        this.plata = plata;
        this.korisnickoIme=korisnickoIme;
        this.lozinka=lozinka;
    }

    public double getPlata() { return plata; }
    public void setPlata(double plata) { this.plata = plata; }

    public String getKorisnickoIme(){return this.korisnickoIme;}
    public void setKorisnickoIme(String korisnickoIme){this.korisnickoIme=korisnickoIme;}

    public String getLozinka(){return this.lozinka;}
    public void setLozinka(String lozinka){this.lozinka=lozinka;}

    @Override
    public String toString() {
        return "Zaposleni{" +
                "zaposleniID=" + getIdKorisnik() +
                ", ime='" + getIme() + '\'' +
                ", prezime='" + getPrezime() + '\'' +
                ", plata='" + plata + '\'' +
                '}';
    }
}

