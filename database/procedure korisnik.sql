use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajKorisnikProc(
    IN p_idKorisnik INT,
    IN p_ime VARCHAR(45),
    IN p_prezime VARCHAR(45)
)
BEGIN
    INSERT INTO korisnik (idKorisnik, ime, prezime)
    VALUES (p_idKorisnik, p_ime, p_prezime);
END //

-- READ single
CREATE PROCEDURE getKorisnikProc(IN p_idKorisnik INT)
BEGIN
    SELECT * FROM korisnik WHERE idKorisnik = p_idKorisnik;
END //

-- READ ALL
CREATE PROCEDURE getSviKorisniciProc()
BEGIN
    SELECT * FROM korisnik;
END //

-- UPDATE
CREATE PROCEDURE azurirajKorisnikProc(
    IN p_idKorisnik INT,
    IN p_ime VARCHAR(45),
    IN p_prezime VARCHAR(45)
)
BEGIN
    UPDATE korisnik
    SET ime = p_ime,
        prezime = p_prezime
    WHERE idKorisnik = p_idKorisnik;
END //

-- DELETE
CREATE PROCEDURE obrisiKorisnikProc(IN p_idKorisnik INT)
BEGIN
    DELETE FROM korisnik WHERE idKorisnik = p_idKorisnik;
END //

DELIMITER ;
