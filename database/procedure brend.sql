USE mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajBrendProc(
    IN p_idBrend INT,
    IN p_naziv VARCHAR(45),
    IN p_zemlja VARCHAR(45),
    IN p_godina VARCHAR(45)
)
BEGIN
    INSERT INTO brend (idBrend, naziv, zemljaPorijekla, godinaOsnivanja)
    VALUES (p_idBrend, p_naziv, p_zemlja, p_godina);
END //

-- READ single
CREATE PROCEDURE getBrendProc(IN p_idBrend INT)
BEGIN
    SELECT * FROM brend WHERE idBrend = p_idBrend;
END //

-- READ ALL
CREATE PROCEDURE getSviBrendoviProc()
BEGIN
    SELECT * FROM brend;
END //

-- UPDATE
CREATE PROCEDURE azurirajBrendProc(
    IN p_idBrend INT,
    IN p_naziv VARCHAR(45),
    IN p_zemlja VARCHAR(45),
    IN p_godina VARCHAR(45)
)
BEGIN
    UPDATE brend 
    SET naziv = p_naziv,
        zemljaPorijekla = p_zemlja,
        godinaOsnivanja = p_godina
    WHERE idBrend = p_idBrend;
END //

-- DELETE
CREATE PROCEDURE obrisiBrendProc(IN p_idBrend INT)
BEGIN
    DELETE FROM brend WHERE idBrend = p_idBrend;
END //

DELIMITER ;
