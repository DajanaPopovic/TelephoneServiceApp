package model;

public class StavkaRacuna {
    private int idStavkaRacuna;
    private double kolicina;
    private double ukupnaCijena;
    private int racunId;
    private Integer telefonId;
    private Integer opremaId;
    private Integer telefonPopravkaTelefonId;
    private Integer telefonPopravkaPopravkaId;
    private Integer opremaPopravkaPopravkaId;
    private Integer opremaPopravkaOpremaId;

    public StavkaRacuna() {}

    public StavkaRacuna(int idStavkaRacuna, double kolicina, double ukupnaCijena, int racunId,
                        Integer telefonId, Integer opremaId,
                        Integer telefonPopravkaTelefonId, Integer telefonPopravkaPopravkaId,
                        Integer opremaPopravkaPopravkaId, Integer opremaPopravkaOpremaId) {
        this.idStavkaRacuna = idStavkaRacuna;
        this.kolicina = kolicina;
        this.ukupnaCijena = ukupnaCijena;
        this.racunId = racunId;
        this.telefonId = telefonId;
        this.opremaId = opremaId;
        this.telefonPopravkaTelefonId = telefonPopravkaTelefonId;
        this.telefonPopravkaPopravkaId = telefonPopravkaPopravkaId;
        this.opremaPopravkaPopravkaId = opremaPopravkaPopravkaId;
        this.opremaPopravkaOpremaId = opremaPopravkaOpremaId;
    }

    public int getIdStavkaRacuna() { return idStavkaRacuna; }
    public void setIdStavkaRacuna(int idStavkaRacuna) { this.idStavkaRacuna = idStavkaRacuna; }

    public double getKolicina() { return kolicina; }
    public void setKolicina(double kolicina) { this.kolicina = kolicina; }

    public double getUkupnaCijena() { return ukupnaCijena; }
    public void setUkupnaCijena(double ukupnaCijena) { this.ukupnaCijena = ukupnaCijena; }

    public int getRacunId() { return racunId; }
    public void setRacunId(int racunId) { this.racunId = racunId; }

    public Integer getTelefonId() { return telefonId; }
    public void setTelefonId(Integer telefonId) { this.telefonId = telefonId; }

    public Integer getOpremaId() { return opremaId; }
    public void setOpremaId(Integer opremaId) { this.opremaId = opremaId; }

    public Integer getTelefonPopravkaTelefonId() { return telefonPopravkaTelefonId; }
    public void setTelefonPopravkaTelefonId(Integer telefonPopravkaTelefonId) { this.telefonPopravkaTelefonId = telefonPopravkaTelefonId; }

    public Integer getTelefonPopravkaPopravkaId() { return telefonPopravkaPopravkaId; }
    public void setTelefonPopravkaPopravkaId(Integer telefonPopravkaPopravkaId) { this.telefonPopravkaPopravkaId = telefonPopravkaPopravkaId; }

    public Integer getOpremaPopravkaPopravkaId() { return opremaPopravkaPopravkaId; }
    public void setOpremaPopravkaPopravkaId(Integer opremaPopravkaPopravkaId) { this.opremaPopravkaPopravkaId = opremaPopravkaPopravkaId; }

    public Integer getOpremaPopravkaOpremaId() { return opremaPopravkaOpremaId; }
    public void setOpremaPopravkaOpremaId(Integer opremaPopravkaOpremaId) { this.opremaPopravkaOpremaId = opremaPopravkaOpremaId; }

    @Override
    public String toString() {
        return "StavkaRacuna{" +
                "idStavkaRacuna=" + idStavkaRacuna +
                ", kolicina=" + kolicina +
                ", ukupnaCijena=" + ukupnaCijena +
                ", racunId=" + racunId +
                ", telefonId=" + telefonId +
                ", opremaId=" + opremaId +
                ", telefonPopravkaTelefonId=" + telefonPopravkaTelefonId +
                ", telefonPopravkaPopravkaId=" + telefonPopravkaPopravkaId +
                ", opremaPopravkaPopravkaId=" + opremaPopravkaPopravkaId +
                ", opremaPopravkaOpremaId=" + opremaPopravkaOpremaId +
                '}';
    }
}

