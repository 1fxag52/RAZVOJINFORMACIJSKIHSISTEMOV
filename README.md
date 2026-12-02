Anže Pergar, Tim Huber




Aplikacija za nacrtovanje potovanja:
Naredil bom aplikacijo za nactrovanje potovanja,ki vsebuje uporabnika in admina. Uporabnik bo lahko ustvaril oziroma uredil ze obstojece svoje potovanje. Imel bo tudi admina ki bo skrbel za nastala potovanja, pri katerem bo lahko izbrisal že pretekla potovanja  in lahko validira nastala potovanja ce so resnicna. Vsak uporabnik bo lahko komentiral na potovanja in ocenil vse od potovanja do pokrajine do ljudi. Uporabnik lahko naredi potovanje pri katerem specificira lokacijo, datum začetka in konca ter opis.

Backend:
Java 17,
Spring Boot(4.2.0),
Spring Data JPA,
PostgreSql,
Swagger/OpenAPI,

Frontend:
Node.js,
Express.js(5.3.0),
Axios(1.21.1),
cors(2.8.6)
HTML/CSS/JavaSript,


Projekt mape:
-.gitignore(vse datoteke, ki jih git ne rabi)
-Backend:
   .mvn
   .vscode
   .src(vse glavne datoteke kot so Trip.java in getterji in setterji)
     .java/com/example/potovanja
        .controller
          TripController.java
        .model
          Trip.java
        .repository
          PotovanjeRepo.java
        PotovanjeApplication.java
-Frontend:
  public:
    index.html(spletna stran/izgled)
  server.js(server na katerem lezi ta stran)
  package.json(dependicies)
-README.md(opis projekta)


Navodila za zacetek:
Namesti Javo,Node, PostgreSQL in git, prej kot zacnemo,
s pgAdminom naredimo novo bazo in damo v application.properties naso ime baze in geslo za dostop.
Poskrbimo za maven in vse odvisnosti, potem zazenemo mvnw.cmd spring-boot:run da zacnemo bazo,
potem zazenemo nas server s node server.js


Navodila za razvijalce:
1: Kloniras moj repozitorij na svoj računalnik
  git clone<"povezava>
2: Po spremembah in jih shranimo in potrdimo
  git add
  git commin -m "Opis spremembe"
3:Potisnes spremembe na git
  git push origin


Standardi kodiranja:
Uprabljamo camelCase pri Javi,


Povezava:IRS NUJNO/docs/user-stories_v2.md

