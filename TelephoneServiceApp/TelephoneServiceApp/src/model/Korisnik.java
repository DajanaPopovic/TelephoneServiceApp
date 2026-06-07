package model;

public class Korisnik {
    private int idKorisnik;
    private String ime;
    private String prezime;

    public Korisnik() {}

    public Korisnik(int idKorisnik, String ime, String prezime) {
        this.idKorisnik = idKorisnik;
        this.ime = ime;
        this.prezime = prezime;
    }

    public int getIdKorisnik() { return idKorisnik; }
    public void setIdKorisnik(int idKorisnik) { this.idKorisnik = idKorisnik; }

    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }

    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }

    @Override
    public String toString() {
        return "Korisnik{" +
                "korisnikID=" + idKorisnik +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                '}';
    }
}
