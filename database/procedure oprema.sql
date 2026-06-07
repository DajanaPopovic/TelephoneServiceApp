USE mydb;

-- CREATE
DELIMITER //
CREATE PROCEDURE dodaj_opremu(
    IN p_naziv VARCHAR(100),
    IN p_cijena DECIMAL(10,2),
    IN p_tip VARCHAR(50),
    IN p_idTelefon INT,
    IN p_idBrend INT,
    IN p_idModel INT
)
BEGIN
    INSERT INTO oprema(naziv, cijena, tip, idTelefon, idBrend, idModel)
    VALUES (p_naziv, p_cijena, p_tip, p_idTelefon, p_idBrend, p_idModel);
END //
DELIMITER ;

-- READ by ID
DELIMITER //
CREATE PROCEDURE get_oprema(IN p_idOprema INT)
BEGIN
    SELECT * FROM oprema WHERE idOprema = p_idOprema;
END //
DELIMITER ;

-- READ ALL
DELIMITER //
CREATE PROCEDURE get_sva_oprema()
BEGIN
    SELECT * FROM oprema;
END //
DELIMITER ;

-- UPDATE
DELIMITER //
CREATE PROCEDURE azuriraj_opremu(
    IN p_idOprema INT,
    IN p_naziv VARCHAR(100),
    IN p_cijena DECIMAL(10,2),
    IN p_tip VARCHAR(50),
    IN p_idTelefon INT,
    IN p_idBrend INT,
    IN p_idModel INT
)
BEGIN
    UPDATE oprema 
    SET naziv = p_naziv, cijena = p_cijena, tip = p_tip,
        idTelefon = p_idTelefon, idBrend = p_idBrend, idModel = p_idModel
    WHERE idOprema = p_idOprema;
END //
DELIMITER ;

-- DELETE
DELIMITER //
CREATE PROCEDURE obrisi_opremu(IN p_idOprema INT)
BEGIN
    DELETE FROM oprema WHERE idOprema = p_idOprema;
END //
DELIMITER ;

-- FILTRIRANJE
DELIMITER //
CREATE PROCEDURE filtriraj_opremu(
    IN p_naziv VARCHAR(100),
    IN p_cijena DECIMAL(10,2),
    IN p_tip VARCHAR(50),
    IN p_idTelefon INT,
    IN p_idBrend INT,
    IN p_idModel INT
)
BEGIN
    SELECT * FROM oprema o
    WHERE (p_naziv IS NULL OR o.naziv LIKE CONCAT('%', p_naziv, '%'))
      AND (p_cijena IS NULL OR o.cijena <= p_cijena)
      AND (p_tip IS NULL OR o.tip = p_tip)
      AND (p_idTelefon IS NULL OR o.idTelefon = p_idTelefon)
      AND (p_idBrend IS NULL OR o.idBrend = p_idBrend)
      AND (p_idModel IS NULL OR o.idModel = p_idModel);
END //
DELIMITER ;

-- PRETRAGA PO MODELU
DELIMITER //
CREATE PROCEDURE pretrazi_po_nazivu_modela(IN p_nazivModela VARCHAR(100))
BEGIN
    SELECT o.* 
    FROM oprema o
    JOIN model m ON o.idModel = m.idModel
    WHERE LOWER(m.nazivModela) LIKE CONCAT('%', LOWER(p_nazivModela), '%');
END //
DELIMITER ;

-- STANJE OPREME
DELIMITER //
CREATE PROCEDURE get_stanje_opreme()
BEGIN
    SELECT o.idOprema, o.naziv, o.tip, o.cijena,
           m.kolicina, m.naziv AS model_naziv,
           b.naziv AS brend_naziv
    FROM oprema o
    JOIN model m ON o.idModel = m.idModel
    JOIN brend b ON o.idBrend = b.idBrend;
END //
DELIMITER ;






