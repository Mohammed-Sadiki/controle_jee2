# Projet 26 — Concessionnaire automobile

Application web J2EE (Servlets, JSP/JSTL/EL, JPA/Hibernate) déployable sur WildFly avec la source de données `java:jboss/datasources/ExampleDS` (H2).

## Environnement technique
- Java 17
- Maven 3.9 (`./mvnw`)
- WildFly + H2 (`java:jboss/datasources/ExampleDS`)
- Jakarta EE (Servlets, JSP, JSTL, EL, JPA / Hibernate)

## Compilation et génération du WAR
```bash
./mvnw clean package
```
Le fichier généré se trouve dans `target/cc-1.0-SNAPSHOT.war`.

## Comptes de démonstration
- Client : `client@concession.ma` / `client123`
- Vendeur : `vendeur@concession.ma` / `vendeur123`

## Points de contrôle
- **CP1** : Configuration Maven, `persistence.xml`, `web.xml`
- **CP2** : Entités JPA (`Vehicule`, `Client`, `Essai`)
- **CP3** : Couche DAO (JPQL, transactions explicites, fermeture `EntityManager` dans `finally`)
- **CP4** : Vitrine (`VitrineServlet`, `vitrine.jsp`)
- **CP5** : Demandes d'essai et pattern PRG (`EssaiServlet`, `essais.jsp`)
- **CP6** : Authentification, garde vendeur et vente (`AuthServlet`, `AuthFiltre`, `VenteServlet`, double vente refusée)
