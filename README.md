# oil_demo

Projet de démonstration pour la mise en place d'une application Spring Boot avec une architecture en couches (`controllers`, `service`, `repositories`, `model`), une API REST (`/users`) et une base de données H2 en mémoire.

## Versions

- **Java** : 25
- **Spring Boot** : 4.2.0 (`io.spring.dependency-management` 1.1.7)
- **Gradle** : 9.9.3 (Wrapper inclus)

## Contenu du projet

- `model/User` : entité JPA (`users`)
- `repositories/UserRepository` : accès aux données via Spring Data JPA
- `service/UserService` : logique métier
- `controllers/UserController` : endpoints REST (`/users`, `/users/{id}`)
- `application.properties` : serveur sur le port `8081`, base H2 en mémoire (`jdbc:h2:mem:devDb`) et console H2 activée (`/h2-console`)

## Dépendances

- `spring-boot-starter-webmvc` : API REST / Spring MVC
- `spring-boot-starter-data-jpa` : persistance JPA
- `h2` & `spring-boot-h2console` : base de données H2 en mémoire et console web
- `lombok` : réduction du code boilerplate

## Lancement

```bash
./gradlew bootRun
```
