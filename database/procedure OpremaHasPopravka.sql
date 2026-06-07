USE mydb;

DELIMITER //

-- CREATE
DROP PROCEDURE IF EXISTS dodajOpremaHasPopravkaProc;
//
CREATE PROCEDURE dodajOpremaHasPopravkaProc(
    IN p_idPopravka INT,
    IN p_idOprema INT,
    IN p_opis VARCHAR(255),
    IN p_datumZavrsetka DATE,
    IN p_cijena DOUBLE
)
BEGIN
    -- provjera da li postoji Oprema
    IF NOT EXISTS (SELECT 1 FROM OPREMA WHERE idOPREMA = p_idOprema) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Greška: Oprema ne postoji';
    END IF;

    -- provjera da li postoji Popravka
    IF NOT EXISTS (SELECT 1 FROM POPRAVKA WHERE idPOPRAVKA = p_idPopravka) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Greška: Popravka ne postoji';
    END IF;

    INSERT INTO OPREMA_has_POPRAVKA (idPOPRAVKA, idOPREMA, opis, datumZavrsetka, cijena)
    VALUES (p_idPopravka, p_idOprema, p_opis, p_datumZavrsetka, p_cijena);
END;
//

-- READ ONE
DROP PROCEDURE IF EXISTS getOpremaHasPopravkaProc;
//
CREATE PROCEDURE getOpremaHasPopravkaProc(
    IN p_idOprema INT,
    IN p_idPopravka INT
)
BEGIN
    SELECT idOPREMA,
           idPOPRAVKA,
           opis,
           datumZavrsetka,
           cijena
    FROM OPREMA_has_POPRAVKA
    WHERE idOPREMA = p_idOprema
      AND idPOPRAVKA = p_idPopravka;
END;
//

-- READ ALL
DROP PROCEDURE IF EXISTS getSveOpremaHasPopravkaProc;
//
CREATE PROCEDURE getSveOpremaHasPopravkaProc()
BEGIN
    SELECT * FROM OPREMA_has_POPRAVKA;
END;
//

-- UPDATE
DROP PROCEDURE IF EXISTS azurirajOpremaHasPopravkaProc;
//
CREATE PROCEDURE azurirajOpremaHasPopravkaProc(
    IN p_idOprema INT,
    IN p_idPopravka INT,
    IN p_opis VARCHAR(255),
    IN p_datumZavrsetka DATE,
    IN p_cijena DOUBLE
)
BEGIN
    UPDATE OPREMA_has_POPRAVKA
    SET opis = p_opis,
        datumZavrsetka = p_datumZavrsetka,
        cijena = p_cijena
    WHERE idOPREMA = p_idOprema AND idPOPRAVKA = p_idPopravka;
END;
//

-- DELETE
DROP PROCEDURE IF EXISTS obrisiOpremaHasPopravkaProc;
//
CREATE PROCEDURE obrisiOpremaHasPopravkaProc(
    IN p_idOprema INT,
    IN p_idPopravka INT
)
BEGIN
    DELETE FROM OPREMA_has_POPRAVKA
    WHERE idOPREMA = p_idOprema AND idPOPRAVKA = p_idPopravka;
END;
//

-- READ zavrsene / nezavrsene
DROP PROCEDURE IF EXISTS getOpremaPopravkeZavrseneProc;
//
CREATE PROCEDURE getOpremaPopravkeZavrseneProc(
    IN pZavrsene BOOLEAN
)
BEGIN
    IF pZavrsene THEN
        SELECT * FROM OPREMA_has_POPRAVKA WHERE datumZavrsetka < CURRENT_DATE;
    ELSE
        SELECT * FROM OPREMA_has_POPRAVKA WHERE datumZavrsetka >= CURRENT_DATE OR datumZavrsetka IS NULL;
    END IF;
END;
//

DELIMITER ;




