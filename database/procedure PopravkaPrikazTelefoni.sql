use mydb;

DELIMITER //

-- Popravke telefona u toku
CREATE PROCEDURE getPopravkeTelefoniUTokuProc()
BEGIN
    SELECT p.idPOPRAVKA, p.KUPAC_KORISNIK_idKORISNIK, p.ZAPOSLENI_KORISNIK_idKORISNIK,
           thp.idTELEFON, thp.Opis, thp.DatumZavrsetka, thp.Cijena
    FROM popravka p
    JOIN telefon_has_popravka thp ON p.idPOPRAVKA = thp.idPOPRAVKA
    WHERE thp.DatumZavrsetka IS NULL OR thp.DatumZavrsetka > CURDATE();
END //

-- Završene popravke telefona
CREATE PROCEDURE getZavrsenePopravkeTelefoniProc()
BEGIN
    SELECT p.idPOPRAVKA, p.KUPAC_KORISNIK_idKORISNIK, p.ZAPOSLENI_KORISNIK_idKORISNIK,
           thp.idTELEFON, thp.Opis, thp.DatumZavrsetka, thp.Cijena
    FROM popravka p
    JOIN telefon_has_popravka thp ON p.idPOPRAVKA = thp.idPOPRAVKA
    WHERE thp.DatumZavrsetka IS NOT NULL AND thp.DatumZavrsetka <= CURDATE();
END //

DELIMITER ;
