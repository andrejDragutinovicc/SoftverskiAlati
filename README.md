# ProdajaPica — Spring Boot CRUD aplikacija

Projektni rad za predmet **Softverski alati**. Klasicna troslojna Spring Boot
aplikacija (REST) za prodaju pica, sa CRUD sistemskim operacijama nad domenskim
klasama, JPA perzistencijom, JSON podrskom, JUnit Jupiter testovima i JavaDoc
dokumentacijom.

## Tehnologije
- Java 17, **Maven** (build, testovi, biblioteke)
- Spring Boot 3.3.4 (Web, Data JPA, Validation)
- MySQL (pokrenuta aplikacija) / H2 (testovi)
- JUnit Jupiter + Mockito (testiranje)
- springdoc-openapi (Swagger UI)
- Jackson (JSON serijalizacija + perzistencija u JSON fajlove)

## Domenske klase (11)
`Grad`, `Pice`, `StrucnaSprema`, `Prodavac`, `Kupac` (apstraktna) →
**`PravnoLice` / `FizickoLice`** (specijalizacija, JPA `JOINED`),
`Racun`, `StavkaRacuna`, `Pss` (asocijativna klasa Prodavac–StrucnaSprema).

## Arhitektura (slojevi)
```
controller  ->  service  ->  repository (EntityManager)  ->  baza
                  |  ^
                mapper (DTO <-> entity)
```
Bazni interfejsi: `MyEntity`, `Dto`, `DtoEntityMapper<T,E>`, `MyAppRepository<E,ID>`.

## Sistemske operacije
Svaki entitet ima CRUD operacije (`findAll`, `findById`, `create`, `update`,
`delete`) u svom servisu — ukupno preko 12 sistemskih operacija. Dodatno:
izvoz/uvoz podataka u JSON fajlove (`JsonExportServis`).

## Pokretanje
Potreban je MySQL na `localhost:3306` (korisnik `root`/`root`); baza
`prodaja_pica` se kreira automatski.

```bash
mvn spring-boot:run
```
- REST API: `http://localhost:8080/api/...`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Testovi (bez MySQL-a, koriste H2)
```bash
mvn test
```

## JavaDoc
```bash
mvn javadoc:javadoc
# rezultat: target/site/apidocs/index.html
```

## Primeri zahteva
```http
POST /api/grad           {"naziv":"Beograd"}
POST /api/pravno-lice    {"ime":"Pera","prezime":"Peric","gradId":1,"pib":"123","nazivFirme":"ABC doo"}
POST /api/fizicko-lice   {"ime":"Mika","prezime":"Mikic","gradId":1,"jmbg":"0101990800000"}
GET  /api/kupac          # vraca i pravna i fizicka lica
POST /api/json/export/pica
```
