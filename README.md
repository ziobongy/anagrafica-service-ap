# AnagraficaService

Applicativo Spring Boot per la gestione delle anagrafiche di basi, ingredienti e pizze.

## Endpoints principali

- `/bases` CRUD per le basi
- `/ingredients` CRUD per gli ingredienti
- `/pizzas` CRUD per le pizze

## Build & Run

```sh
./mvnw clean install
java -jar target/*.jar
```

Oppure con Docker:

```sh
docker build -t anagraficaservice .
docker run -p 8082:8082 anagraficaservice
```

## Configurazione

Vedi `src/main/resources/application.yaml` per le variabili d'ambiente richieste (DB, RabbitMQ, ecc).
