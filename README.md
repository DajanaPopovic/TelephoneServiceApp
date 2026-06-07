# TelephoneServiceApp — Trgovina i servis telefona i prateće opreme

Ovaj projekat predstavlja rješenje projektnog zadatka u okviru predmeta **Baze podataka** na Elektrotehničkom fakultetu Banja Luka. Aplikacija omogućava upravljanje prodajom i servisom mobilnih telefona i prateće opreme.

## Karakteristike aplikacije

- **Upravljanje telefonima i opremom:** Dodavanje, pretraga i pregled stanja telefona i prateće opreme u sistemu.
- **Servisni nalozi:** Unos servisnih naloga, praćenje popravki u toku i pregled završenih popravki za telefone i opremu.
- **Prodaja:** Kreiranje računa, dodavanje stavki i pregled svih izdatih računa.
- **Autentifikacija:** Prijava korisnika putem login ekrana prije pristupa sistemu.

## Tehnologije

- **Jezik:** Java
- **GUI:** JavaFX (FXML)
- **Baza podataka:** MySQL
- **Konekcija sa bazom:** JDBC (mysql-connector)
- **Build alat:** IntelliJ IDEA

## Struktura projekta

```
TelephoneServiceApp/
├── src/
│   ├── Main.java
│   ├── controller/        # Kontroleri za sve ekrane
│   ├── dao/               # Sloj za komunikaciju sa bazom podataka
│   └── model/             # Modeli podataka
├── resources/
│   └── view/              # FXML fajlovi (ekrani aplikacije)
database/
├── skripta.sql            # Kreiranje baze i tabela
├── podaci.sql             # Inicijalni podaci
├── model.mwb              # ER dijagram (MySQL Workbench)
├── model_slika.png        # Slika ER dijagrama
└── procedure *.sql        # Stored procedure i trigeri
```

## Postavljanje i pokretanje

### 1. Baza podataka

1. Otvorite MySQL Workbench ili drugi MySQL klijent
2. Pokrenite `database/skripta.sql` da kreirate bazu i tabele
3. Pokrenite `database/podaci.sql` da unesete inicijalne podatke
4. Pokrenite sve `procedure *.sql` fajlove

### 2. Konfiguracija konekcije

U fajlu `src/dao/DBConnection.java` unesite vaše podatke za konekciju:

```java
private static final String URL = "jdbc:mysql://localhost:3306/mydb";
private static final String USER = "root";
private static final String PASSWORD = "vasa_lozinka";
```

### 3. Pokretanje aplikacije

Otvorite projekat u IntelliJ IDEA i pokrenite `Main.java`.

## Autor

Dajana Popović
