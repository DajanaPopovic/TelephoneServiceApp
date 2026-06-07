use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajPopravkuProc(
    IN p_kupacId INT,
    IN p_zaposleniId INT,
    OUT p_idPopravka INT
)
BEGIN
    INSERT INTO POPRAVKA (KUPAC_KORISNIK_idKORISNIK, ZAPOSLENI_KORISNIK_idKORISNIK)
    VALUES (p_kupacId, p_zaposleniId);
    
    SET p_idPopravka = LAST_INSERT_ID();
END //

-- READ po id
CREATE PROCEDURE getPopravkaProc(IN p_idPopravka INT)
BEGIN
    SELECT * FROM POPRAVKA WHERE idPOPRAVKA = p_idPopravka;
END //

-- READ svi
CREATE PROCEDURE getSvePopravkeProc()
BEGIN
    SELECT * FROM POPRAVKA;
END //

-- UPDATE
CREATE PROCEDURE azurirajPopravkuProc(
    IN p_idPopravka INT,
    IN p_kupacId INT,
    IN p_zaposleniId INT
)
BEGIN
    UPDATE POPRAVKA
    SET KUPAC_KORISNIK_idKORISNIK = p_kupacId,
        ZAPOSLENI_KORISNIK_idKORISNIK = p_zaposleniId
    WHERE idPOPRAVKA = p_idPopravka;
END //

-- DELETE
CREATE PROCEDURE obrisiPopravkuProc(IN p_idPopravka INT)
BEGIN
    DELETE FROM POPRAVKA WHERE idPOPRAVKA = p_idPopravka;
END //

DELIMITER ;
