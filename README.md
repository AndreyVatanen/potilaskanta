Tämä projekti syntyi halusta opetella rakentamaan hieman laajempaa, oikean maailman logiikkaa muistuttavaa backend-sovellusta Spring Bootilla. Sovellus toimii yksinkertaistettuna potilastietojärjestelmänä, johon voidaan tallentaa potilaiden perustietoja, diagnooseja, lääkkeitä, hoitojaksoja, hoitoyksiköitä ja henkilökuntaa.

Palvelu käyttää PostgreSQL-tietokantaa, ja kaikki tiedot tallennetaan sinne. Sovelluksen rajapinnat on toteutettu REST-tyyliin ja niitä voi testata esimerkiksi IntelliJ:n HTTP-tiedostoilla.


Mitä järjestelmällä voi tehdä?

Potilaat
- Lisätä uuden potilaan
- Hakea potilaita ID:n perusteella
- Poistaa potilaan
- Katsoa kaikkien potilaiden listauksen

Diagnoosit
- Lisätä diagnooseja potilaalle
- Poistaa yksittäisen diagnoosin

Lääkelista
- Lisätä lääkkeitä potilaalle
- Poistaa lääkkeitä lääkelistalta

Hoitojaksot
- Luoda hoitojaksoja
- Liittää hoitojakso potilaaseen
- Hakea potilaan hoitojaksot
- Liittää hoitojakso hoitoyksikköön

Hoitoyksiköt
- Luoda hoitoyksiköitä (esim. Päivystys, Sisätaudit, Fysioterapia)
- Katsoa kaikki yksiköt
- Poistaa yksikön

Henkilökunta
- Luoda työntekijöitä
- Liittää työntekijä hoitojaksoon (esim. hoitava lääkäri)
. Liittää työntekijä hoitoyksikköön
- Hakea työntekijöitä

--------------------------------------------------------------
Tekniset ratkaisut

Spring Boot – Rest Controllerit, palvelukerros, JPA-kartoitukset

PostgreSQL – tiedot tallennetaan relaatiokantaan

Spring Data JPA – entiteettien välinen logiikka ja kyselyt

Lombok – dataluokkien siistiminen (getterit/setterit)

JSON-annotaatiot – vältetään äärettömät rekursiot monimutkaisissa relaatioissa


Relaatiot lyhyesti

Projektissa on mukana erilaisia JPA-suhteita:

- OneToMany / ManyToOne potilas > diagnoosit / lääkkeet / hoitojaksot
- ManyToMany hoitoyksikkö <> hoitojakso
- ManyToMany henkilokunta <> hoitojakso
- ManyToMany henkilokunta <> hoitoyksikkö


Miten projekti ajetaan?
Asenna PostgreSQL ja luo tietokanta:
CREATE DATABASE potilaskanta;
aja sovellus: mvn spring-boot:run

muokkaa myös src/main/resources/application.properties-tiedostoon omat PostgreSQL-tunnuksesi.
Esimerkki:

spring.datasource.url=jdbc:postgresql://localhost:5432/potilaskanta
spring.datasource.username=oma_kayttaja <- muokkaa tämä 
spring.datasource.password=oma_salasana <- muokkaa tämä 

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect


 




