use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajModelProc(
    IN p_idModel INT,
    IN p_naziv VARCHAR(100),
    IN p_kolicina DOUBLE
)
BEGIN
    INSERT INTO model (idModel, naziv, kolicina)
    VALUES (p_idModel, p_naziv, p_kolicina);
END //

-- READ single
CREATE PROCEDURE getModelProc(IN p_idModel INT)
BEGIN
    SELECT * FROM model WHERE idModel = p_idModel;
END //

-- READ ALL
CREATE PROCEDURE getSviModeliProc()
BEGIN
    SELECT * FROM model;
END //

-- UPDATE
CREATE PROCEDURE azurirajModelProc(
    IN p_idModel INT,
    IN p_naziv VARCHAR(100),
    IN p_kolicina DOUBLE
)
BEGIN
    UPDATE model
    SET naziv = p_naziv,
        kolicina = p_kolicina
    WHERE idModel = p_idModel;
END //

-- DELETE
CREATE PROCEDURE obrisiModelProc(IN p_idModel INT)
BEGIN
    DELETE FROM model WHERE idModel = p_idModel;
END //

DELIMITER ;
