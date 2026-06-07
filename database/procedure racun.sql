use mydb;

DELIMITER //

-- CREATE
CREATE PROCEDURE dodajRacunProc(
    IN pIznos DOUBLE,
    IN pDatumPlacanja DATE,
    IN pNacinPlacanja VARCHAR(50),
    IN pKupacId INT,
    IN pZaposleniId INT,
    OUT pIdRacun INT
)
BEGIN
    INSERT INTO RACUN (Iznos, DatumPlacanja, NacinPlacanja, KUPAC_KORISNIK_idKORISNIK, ZAPOSLENI_KORISNIK_idKORISNIK)
    VALUES (pIznos, pDatumPlacanja, pNacinPlacanja, pKupacId, pZaposleniId);
    SET pIdRacun = LAST_INSERT_ID();
END //

-- READ by ID
CREATE PROCEDURE getRacunProc(IN pIdRacun INT)
BEGIN
    SELECT * FROM RACUN WHERE idRACUN = pIdRacun;
END //

-- READ all
CREATE PROCEDURE getSviRacuniProc()
BEGIN
    SELECT * FROM RACUN;
END //

-- UPDATE
CREATE PROCEDURE azurirajRacunProc(
    IN pIdRacun INT,
    IN pIznos DOUBLE,
    IN pDatumPlacanja DATE,
    IN pNacinPlacanja VARCHAR(50),
    IN pKupacId INT,
    IN pZaposleniId INT
)
BEGIN
    UPDATE RACUN
    SET Iznos = pIznos,
        DatumPlacanja = pDatumPlacanja,
        NacinPlacanja = pNacinPlacanja,
        KUPAC_KORISNIK_idKORISNIK = pKupacId,
        ZAPOSLENI_KORISNIK_idKORISNIK = pZaposleniId
    WHERE idRACUN = pIdRacun;
END //

-- DELETE
CREATE PROCEDURE obrisiRacunProc(IN pIdRacun INT)
BEGIN
    DELETE FROM RACUN WHERE idRACUN = pIdRacun;
END //

DELIMITER ;
