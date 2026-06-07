use mydb;

DELIMITER //

-- Popravke u toku (DatumZavrsetka je NULL ili u budućnosti)
CREATE PROCEDURE getPopravkeUTokuProc()
BEGIN
    SELECT p.idPOPRAVKA, p.KUPAC_KORISNIK_idKORISNIK, p.ZAPOSLENI_KORISNIK_idKORISNIK,
           thp.idOPREMA, thp.Opis, thp.DatumZavrsetka, thp.Cijena
    FROM popravka p
    JOIN oprema_has_popravka thp ON p.idPOPRAVKA = thp.idPOPRAVKA
    WHERE thp.DatumZavrsetka IS NULL OR thp.DatumZavrsetka > CURDATE();
END //

-- Završene popravke (DatumZavrsetka je danas ili u prošlosti)
CREATE PROCEDURE getZavrsenePopravkeProc()
BEGIN
    SELECT p.idPOPRAVKA, p.KUPAC_KORISNIK_idKORISNIK, p.ZAPOSLENI_KORISNIK_idKORISNIK,
           thp.idOPREMA, thp.Opis, thp.DatumZavrsetka, thp.Cijena
    FROM popravka p
    JOIN oprema_has_popravka thp ON p.idPOPRAVKA = thp.idPOPRAVKA
    WHERE thp.DatumZavrsetka IS NOT NULL AND thp.DatumZavrsetka <= CURDATE();
END //

DELIMITER ;
