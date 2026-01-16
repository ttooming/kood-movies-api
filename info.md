# Movie API projekt

## Projekti eesmärk
Selle projekti eesmärk on luua lihtne REST API Java Spring Booti abil,
mis kasutab SQLite andmebaasi.
Projekt on õppimise eesmärgil ning liigub samm-sammult
baasi tööle saamisest kuni päris API endpointideni.

## Hetke seis
- Spring Boot rakendus käivitub edukalt
- Tomcat server töötab aadressil http://localhost:8080
- SQLite andmebaas on ühendatud ja luuakse automaatselt (`movie.db`)
- Hibernate ja JPA on seadistatud
- Lisatud on lihtne `HelloController`, et kontrollida,
  kas API töötab brauseris

Kui avada:
http://localhost:8080  
siis kuvatakse:
**"Hello World 👋 Movie API töötab"**

## Kasklused
.\gradlew clean build
.\gradlew bootRun


## Tehtud muudatused
- Täiendatud `build.gradle` faile SQLite ja Hibernate dialecti jaoks
- Lisatud andmebaasi seadistused `application.properties` faili
- Lisatud `HelloController` testimiseks
- Andmebaasifail asub projekti juurkaustas

## Järgmised sammud
- Lisada controller päris andmete jaoks
- Testida endpoint’e Postmaniga
- Vajadusel täpsustada projekti struktuuri

## Märkus
Projekt on hetkel teadlikult hoitud lihtne,
et baas oleks arusaadav enne keerukama loogika lisamist.

## Projekti ülesehitus

Projekt järgib Spring Booti tavapärast struktuuri.

- `src/main/java/kood/mdb`
  - `MdbApplication.java` – rakenduse käivitamise klass
  - `HelloController.java` – lihtne testkontroller, et kontrollida,
    kas server töötab ja vastab brauserile

- `src/main/resources`
  - `application.properties` – andmebaasi ja JPA seadistused

- `src/test/java/kood/mdb`
  - `MdbApplicationTests.java` – algne automaatne testklass

- Projekti juurkaustas:
  - `build.gradle` – sõltuvused ja projektiseaded
  - `movie.db` – SQLite andmebaas, mis luuakse automaatselt
