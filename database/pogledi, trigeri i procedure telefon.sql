USE mydb;

-- Pogled za sve telefone
CREATE OR REPLACE VIEW vw_svi_telefoni AS
SELECT * FROM telefon;

-- Pogled za stanje telefona
CREATE OR REPLACE VIEW vw_stanje_telefona AS
SELECT t.idTelefon, m.naziv AS model, b.naziv AS brend, 
       t.specifikacije, t.cijena, m.kolicina
FROM telefon t
JOIN model m ON t.idModel = m.idModel
JOIN brend b ON t.idBrend = b.idBrend;

-- Pogled za nazive brendova
CREATE OR REPLACE VIEW vw_nazivi_brendova AS
SELECT naziv FROM brend;

-- Pogled za nazive modela
CREATE OR REPLACE VIEW vw_nazivi_modela AS
SELECT naziv FROM model;

-- Pogled za DTO
CREATE OR REPLACE VIEW vw_telefoni_dto AS
SELECT t.idTelefon, m.naziv AS model_naziv, b.naziv AS brend_naziv
FROM telefon t
JOIN model m ON t.idModel = m.idModel
JOIN brend b ON t.idBrend = b.idBrend;

-- Procedura za dodavanje
DELIMITER //
CREATE PROCEDURE dodaj_telefon(IN p_id INT, IN p_cijena DOUBLE, IN p_spec TEXT, IN p_brend INT, IN p_model INT)
BEGIN
    INSERT INTO telefon (idTelefon, cijena, specifikacije, idBrend, idModel)
    VALUES (p_id, p_cijena, p_spec, p_brend, p_model);
END //
DELIMITER ;

-- Procedura za dobavljanje jednog
DELIMITER //
CREATE PROCEDURE get_telefon(IN p_id INT)
BEGIN
    SELECT * FROM telefon WHERE idTelefon = p_id;
END //
DELIMITER ;

-- Procedura update
DELIMITER //
CREATE PROCEDURE azuriraj_telefon(IN p_id INT, IN p_cijena DOUBLE, IN p_spec TEXT, IN p_brend INT, IN p_model INT)
BEGIN
    UPDATE telefon SET cijena=p_cijena, specifikacije=p_spec, idBrend=p_brend, idModel=p_model
    WHERE idTelefon = p_id;
END //
DELIMITER ;

-- Procedura delete
DELIMITER //
CREATE PROCEDURE obrisi_telefon(IN p_id INT)
BEGIN
    DELETE FROM telefon WHERE idTelefon = p_id;
END //
DELIMITER ;

-- Procedura filtriranje
DELIMITER //
CREATE PROCEDURE filtriraj_telefone(IN p_model INT, IN p_brend INT, IN p_cijena DOUBLE)
BEGIN
    SELECT * FROM telefon
    WHERE (p_model IS NULL OR idModel = p_model)
      AND (p_brend IS NULL OR idBrend = p_brend)
      AND (p_cijena IS NULL OR cijena <= p_cijena);
END //
DELIMITER ;

-- Procedura pretraga po modelu
DELIMITER //
CREATE PROCEDURE pretrazi_po_modelu(IN p_naziv VARCHAR(100))
BEGIN
    SELECT t.* FROM telefon t
    JOIN model m ON t.idModel = m.idModel
    WHERE LOWER(m.naziv) LIKE CONCAT('%', LOWER(p_naziv), '%');
END //
DELIMITER ;

-- Procedura detalji
DELIMITER //
CREATE PROCEDURE get_detalji_telefona(IN p_id INT)
BEGIN
    SELECT t.idTelefon, b.naziv AS brend, m.naziv AS model, t.specifikacije, t.cijena
    FROM telefon t
    JOIN brend b ON t.idBrend = b.idBrend
    JOIN model m ON t.idModel = m.idModel
    WHERE t.idTelefon = p_id;
END //
DELIMITER ;

-- Procedura za ID po nazivu
DELIMITER //
CREATE PROCEDURE get_id_brenda(IN p_naziv VARCHAR(100))
BEGIN
    SELECT idBrend FROM brend WHERE naziv = p_naziv;
END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE get_id_modela(IN p_naziv VARCHAR(100))
BEGIN
    SELECT idModel FROM model WHERE naziv = p_naziv;
END //
DELIMITER ;model

modelDELIMITER //
CREATE TRIGGER trg_prodaja_smanji_kolicinu
AFTER INSERT ON stavka_racuna
FOR EACH ROW
BEGIN
    UPDATE model 
    SET kolicina = kolicina - NEW.kolicina
    WHERE idModel = (
        SELECT t.idModel 
        FROM telefon t 
        WHERE t.idTelefon = NEW.idTelefon
    );
END //
DELIMITER ;


