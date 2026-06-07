use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajKupcaProc(
    IN p_idKorisnik INT,
    IN p_ime VARCHAR(45),
    IN p_prezime VARCHAR(45),
    IN p_adresa VARCHAR(100),
    IN p_telefon VARCHAR(20)
)
BEGIN
    -- prvo korisnik
    INSERT INTO korisnik (idKorisnik, ime, prezime)
    VALUES (p_idKorisnik, p_ime, p_prezime);

    -- zatim kupac
    INSERT INTO kupac (idKorisnik, adresa, telefon)
    VALUES (p_idKorisnik, p_adresa, p_telefon);
END //

-- READ single
CREATE PROCEDURE getKupacProc(IN p_idKorisnik INT)
BEGIN
    SELECT k.idKorisnik, k.ime, k.prezime, kup.adresa, kup.telefon
    FROM korisnik k
    JOIN kupac kup ON k.idKorisnik = kup.idKorisnik
    WHERE k.idKorisnik = p_idKorisnik;
END //

-- READ ALL
CREATE PROCEDURE getSviKupciProc()
BEGIN
    SELECT k.idKorisnik, k.ime, k.prezime, kup.adresa, kup.telefon
    FROM korisnik k
    JOIN kupac kup ON k.idKorisnik = kup.idKorisnik;
END //

-- UPDATE
CREATE PROCEDURE azurirajKupcaProc(
    IN p_idKorisnik INT,
    IN p_ime VARCHAR(45),
    IN p_prezime VARCHAR(45),
    IN p_adresa VARCHAR(100),
    IN p_telefon VARCHAR(20)
)
BEGIN
    -- prvo korisnik
    UPDATE korisnik
    SET ime = p_ime,
        prezime = p_prezime
    WHERE idKorisnik = p_idKorisnik;

    -- zatim kupac
    UPDATE kupac
    SET adresa = p_adresa,
        telefon = p_telefon
    WHERE idKorisnik = p_idKorisnik;
END //

-- DELETE
CREATE PROCEDURE obrisiKupcaProc(IN p_idKorisnik INT)
BEGIN
    -- prvo kupac
    DELETE FROM kupac WHERE idKorisnik = p_idKorisnik;

    -- zatim korisnik
    DELETE FROM korisnik WHERE idKorisnik = p_idKorisnik;
END //

DELIMITER ;
