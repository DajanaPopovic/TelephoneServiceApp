use mydb;

DELIMITER //

-- CREATE (dodavanje zaposlenog)
CREATE PROCEDURE dodajZaposlenogProc(
    IN pIdKorisnik INT,
    IN pIme VARCHAR(50),
    IN pPrezime VARCHAR(50),
    IN pPlata DOUBLE,
    IN pKorisnickoIme VARCHAR(50),
    IN pLozinka VARCHAR(50)
)
BEGIN
    INSERT INTO KORISNIK (idKorisnik, ime, prezime) VALUES (pIdKorisnik, pIme, pPrezime);
    INSERT INTO ZAPOSLENI (idKorisnik, plata, korisnickoIme, lozinka) 
    VALUES (pIdKorisnik, pPlata, pKorisnickoIme, pLozinka);
END //

-- READ all
CREATE PROCEDURE getSviZaposleniProc()
BEGIN
    SELECT k.idKorisnik, k.ime, k.prezime, z.plata, z.korisnickoIme, z.lozinka
    FROM KORISNIK k
    JOIN ZAPOSLENI z ON k.idKorisnik = z.idKorisnik;
END //

-- READ by username and password
CREATE PROCEDURE getZaposleniByUsernameAndPasswordProc(
    IN pUsername VARCHAR(50),
    IN pPassword VARCHAR(50)
)
BEGIN
    SELECT k.idKorisnik, k.ime, k.prezime, z.plata, z.korisnickoIme, z.lozinka
    FROM ZAPOSLENI z
    JOIN KORISNIK k ON z.idKorisnik = k.idKorisnik
    WHERE z.korisnickoIme = pUsername AND z.lozinka = pPassword;
END //

DELIMITER ;
