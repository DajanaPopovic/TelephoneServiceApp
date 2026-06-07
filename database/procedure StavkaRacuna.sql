use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajStavkuProc(
    IN pKolicina DOUBLE,
    IN pUkupnaCijena DOUBLE,
    IN pRacunId INT,
    IN pTelefonId INT,
    IN pOpremaId INT,
    IN pTelefonPopravkaTelefonId INT,
    IN pTelefonPopravkaPopravkaId INT,
    IN pOpremaPopravkaPopravkaId INT,
    IN pOpremaPopravkaOpremaId INT,
    OUT pIdStavka INT
)
BEGIN
    INSERT INTO stavka_racuna (kolicina, ukupnaCijena, racunId, telefonId, opremaId, 
                               telefonPopravkaTelefonId, telefonPopravkaPopravkaId, 
                               opremaPopravkaPopravkaId, opremaPopravkaOpremaId)
    VALUES (pKolicina, pUkupnaCijena, pRacunId, pTelefonId, pOpremaId, 
            pTelefonPopravkaTelefonId, pTelefonPopravkaPopravkaId, 
            pOpremaPopravkaPopravkaId, pOpremaPopravkaOpremaId);
    SET pIdStavka = LAST_INSERT_ID();
END //

-- READ all
CREATE PROCEDURE getSveStavkeProc()
BEGIN
    SELECT * FROM stavka_racuna;
END //

-- DELETE
CREATE PROCEDURE obrisiStavkuProc(IN pIdStavka INT)
BEGIN
    DELETE FROM stavka_racuna WHERE idStavkaRacuna = pIdStavka;
END //

DELIMITER ;
