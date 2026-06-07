USE mydb;

INSERT INTO BREND (Naziv, ZemljaPorijekla, GodinaOsnivanja)
VALUES 
('Samsung', 'Južna Koreja', '1938'),
('Apple', 'SAD', '1976'),
('Xiaomi', 'Kina', '2010');

INSERT INTO MODEL (Naziv, Kolicina)
VALUES 
('Galaxy S22', 10),
('iPhone 14', 5),
('Redmi Note 11', 8);

INSERT INTO KORISNIK (Ime, Prezime)
VALUES 
('Ivan', 'Ivić'),
('Maja', 'Marković'),
('Sara', 'Jurić'),
('Marko', 'Petrović');

INSERT INTO ZAPOSLENI (idKORISNIK, Plata)
VALUES 
(1, 1200.00),
(2, 1300.00);

INSERT INTO KUPAC (idKORISNIK, Adresa, Telefon)
VALUES 
(3, 'Ulica 1, Grad', '061111111'),
(4, 'Ulica 2, Grad', '062222222');

INSERT INTO TELEFON (Cijena, Specifikacije, idBREND, idMODEL)
VALUES 
(999, '128GB, 8GB RAM', 1, 1),
(1199, '256GB, 6GB RAM', 2, 2),
(499, '64GB, 4GB RAM', 3, 3);

INSERT INTO OPREMA (Naziv, Cijena, Tip, idTELEFON, idBREND, idMODEL)
VALUES 
('Futrola', 20, 'Zaštita', 1, 1, 1),
('Punjač', 35, 'Napajanje', 2, 2, 2),
('Slušalice', 25, 'Audio', 3, 3, 3);

INSERT INTO POPRAVKA (KUPAC_KORISNIK_idKORISNIK, ZAPOSLENI_KORISNIK_idKORISNIK)
VALUES 
(3, 1), 
(4, 2);

INSERT INTO TELEFON_has_POPRAVKA (idTELEFON, idPOPRAVKA, Opis, DatumZavrsetka, Cijena)
VALUES 
(1, 1, 'Zamjena baterije', '2025-07-15', 80);

INSERT INTO OPREMA_has_POPRAVKA (idPOPRAVKA, idOPREMA, Opis, DatumZavrsetka, Cijena)
VALUES 
(2, 2, 'Popravka punjača', '2025-07-16', 15);

INSERT INTO RACUN (Iznos, DatumPlacanja, NacinPlacanja, KUPAC_KORISNIK_idKORISNIK, ZAPOSLENI_KORISNIK_idKORISNIK)
VALUES 
(100, '2025-07-15', 'Gotovina', 3, 1),
(200, '2025-07-16', 'Kartica', 4, 2);

INSERT INTO STAVKA_RACUNA (kolicina, ukupna_cijena, idRACUN, idTELEFON)
VALUES 
(1, 999, 1, 1);

INSERT INTO STAVKA_RACUNA (kolicina, ukupna_cijena, idRACUN, OPREMA_idOPREMA)
VALUES 
(1, 25, 2, 3);

ALTER TABLE KORISNIK
ADD COLUMN korisnickoIme VARCHAR(50);

ALTER TABLE KORISNIK
ADD COLUMN lozinka VARCHAR(50);

ALTER TABLE KORISNIK
DROP COLUMN lozinka,
DROP COLUMN Plata,
DROP COLUMN korisnickoIme;

ALTER TABLE ZAPOSLENI
ADD COLUMN korisnickoIme VARCHAR(50);

ALTER TABLE ZAPOSLENI
ADD COLUMN lozinka VARCHAR(50);

INSERT INTO KORISNIK (Ime, Prezime)
VALUES ('Ana', 'Anić');

INSERT INTO ZAPOSLENI (idKORISNIK, Plata, korisnickoIme, lozinka)
VALUES (5, 1400.00, 'ana123', 'lozinka123');

SELECT * FROM ZAPOSLENI WHERE korisnickoIme = 'ana123' AND lozinka = 'lozinka123';













