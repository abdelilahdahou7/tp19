# TP19: Architecture Microservices

Ce projet illustre une architecture microservices complète mise en œuvre avec l'écosystème Spring Cloud.

## Architecture

Le système est composé de 4 services principaux :

1.  **Eureka Server** (`/Eureka-Server`) : Registre de services (Service Discovery).
2.  **API Gateway** (`/Gateway`) : Point d'entrée unique qui route les requêtes vers les microservices.
3.  **Service Client** (`/service-client`) : Gestion des clients.
4.  **Service Voiture** (`/service-voiture`) : Gestion des voitures.

## Technologies Utilisées

-   **Java 17**
-   **Spring Boot 3.x**
-   **Spring Cloud Netflix Eureka**
-   **Spring Cloud Gateway**
-   **OpenFeign** (Communication inter-services)
-   **H2 Database** (Persistance en mémoire)

## Configuration des Ports

| Service | Port | Description |
| :--- | :--- | :--- |
| **Eureka Server** | `8761` | Tableau de bord et Registre |
| **API Gateway** | `8888` | Proxy inversé |
| **Service Client** | `8081` | Microservice Client |
| **Service Voiture** | `8082` | Microservice Voiture |

## Démarrage

Il est impératif de démarrer les services dans l'ordre suivant :

1.  **Démarrer Eureka Server**
    ```bash
    cd Eureka-Server
    mvn spring-boot:run
    ```
    *Vérifier l'accès sur : [http://localhost:8761](http://localhost:8761)*

2.  **Démarrer les Microservices (Client & Voiture)**
    ```bash
    cd service-client
    mvn spring-boot:run
    ```
    ```bash
    cd service-voiture
    mvn spring-boot:run
    ```

3.  **Démarrer l'API Gateway**
    ```bash
    cd Gateway
    mvn spring-boot:run
    ```

## Accès aux API

Via la Gateway (`localhost:8888`), vous pouvez accéder aux services :

-   **Clients** : `http://localhost:8888/SERVICE-CLIENT/clients`
-   **Voitures** : `http://localhost:8888/SERVICE-VOITURE/voitures`

## Auteurs

-   **Abdelilah Dahou**
