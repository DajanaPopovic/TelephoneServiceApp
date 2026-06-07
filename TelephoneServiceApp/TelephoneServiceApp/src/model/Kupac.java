package model;

public class Kupac extends Korisnik {
    private String adresa;
    private String telefon;

    public Kupac() {}

    public Kupac(int idKorisnik, String ime, String prezime, String adresa, String telefon) {
        super(idKorisnik, ime, prezime);
        this.adresa = adresa;
        this.telefon = telefon;
    }

    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    @Override
    public String toString() {
        return "Kupac{" +
                "kupacID=" + getIdKorisnik() +
                ", ime='" + getIme() + '\'' +
                ", prezime='" + getPrezime() + '\'' +
                ", adresa='" + adresa + '\'' +
                ", brojTelefona='" + telefon + '\'' +
                '}';
    }
}

