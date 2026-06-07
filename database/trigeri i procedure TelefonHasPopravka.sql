use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajTelefonHasPopravkaProc(
    IN pTelefonId INT,
    IN pPopravkaId INT,
    IN pOpis VARCHAR(255),
    IN pDatumZavrsetka DATE,
    IN pCijena DOUBLE
)
BEGIN
    INSERT INTO TELEFON_has_POPRAVKA (idTELEFON, idPOPRAVKA, Opis, DatumZavrsetka, Cijena)
    VALUES (pTelefonId, pPopravkaId, pOpis, pDatumZavrsetka, pCijena);
END //

-- READ by keys
CREATE PROCEDURE getTelefonHasPopravkaProc(
    IN pTelefonId INT,
    IN pPopravkaId INT
)
BEGIN
    SELECT * FROM TELEFON_HAS_POPRAVKA 
    WHERE idTELEFON = pTelefonId AND idPOPRAVKA = pPopravkaId;
END //

-- READ all
CREATE PROCEDURE getSviTelefonHasPopravkaProc()
BEGIN
    SELECT * FROM TELEFON_HAS_POPRAVKA;
END //

-- UPDATE
CREATE PROCEDURE azurirajTelefonHasPopravkaProc(
    IN pTelefonId INT,
    IN pPopravkaId INT,
    IN pOpis VARCHAR(255),
    IN pDatumZavrsetka DATE,
    IN pCijena DOUBLE
)
BEGIN
    UPDATE TELEFON_HAS_POPRAVKA
    SET Opis = pOpis, DatumZavrsetka = pDatumZavrsetka, Cijena = pCijena
    WHERE idTELEFON = pTelefonId AND idPOPRAVKA = pPopravkaId;
END //

-- DELETE
CREATE PROCEDURE obrisiTelefonHasPopravkaProc(
    IN pTelefonId INT,
    IN pPopravkaId INT
)
BEGIN
    DELETE FROM TELEFON_HAS_POPRAVKA
    WHERE idTELEFON = pTelefonId AND idPOPRAVKA = pPopravkaId;
END //

-- READ zavrsene/ne-zavrsene
CREATE PROCEDURE getPopravkeUZavrseneProc(
    IN pZavrsene BOOLEAN
)
BEGIN
    IF pZavrsene THEN
        SELECT * FROM TELEFON_HAS_POPRAVKA WHERE DatumZavrsetka < CURRENT_DATE;
    ELSE
        SELECT * FROM TELEFON_HAS_POPRAVKA WHERE DatumZavrsetka >= CURRENT_DATE;
    END IF;
END //

DELIMITER ;


DELIMITER //

-- Triger pre INSERTA
CREATE TRIGGER trg_check_datumZavrsetka_insert
BEFORE INSERT ON TELEFON_HAS_POPRAVKA
FOR EACH ROW
BEGIN
    IF NEW.DatumZavrsetka < CURRENT_DATE() THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Datum zavrsetka ne moze biti prije danasnjeg datuma.';
    END IF;
END //

DELIMITER ;

