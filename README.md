# FanDuel – Depth Chart Coding Challenge

Tech Stack: Java 17, Spring Boot 3, REST API, SPA UI, JUnit 5

===============================================================

## OVERVIEW

This project implements a complete Depth Chart management system.

It includes:

- A clean Spring Boot REST API
- A modern Single Page Application (SPA) UI (HTML + Bootstrap + JS)
- An in-memory depth chart service
- Clear domain models
- DTO-based API communication
- Custom exception handling
- Unit tests + Integration tests
- JSON-based player registry
- Swagger API documentation

The solution is scalable to additional sports or teams.

===============================================================

## FEATURES IMPLEMENTED

- Add player to depth chart (with or without depth index)
- Remove player from depth chart
- Get backups for a given player and position
- Retrieve full team depth chart

## RUNNING THE APPLICATION

### Requirements
- Java 17+
- Maven 3.8+

### Start the Application

```mvn spring-boot:run```

The app runs at:

http://localhost:8080

===============================================================

## USING THE SPA UI

Open:

http://localhost:8080/ui/app.html

Features:
- Add Player
- Remove Player
- Get Backups
- View Full Depth Chart

===============================================================

## SWAGGER API DOCUMENTATION

Swagger UI is available at:

http://localhost:8080/swagger-ui.html

===============================================================

## RUNNING TESTS

To run all unit + integration tests:

```mvn test```


===============================================================

## ASSUMPTIONS

1. Player numbers are unique identifiers within a team.
2. Depth indexes are zero-based.
3. Only one NFL team is required for the challenge.
4. Data persistence is in-memory by design for simplicity.
5. Positions follow the structure provided by the challenge.

===============================================================

## SCALABILITY

Although the challenge requires only the Tampa Bay Buccaneers, here is how the solution scales:

### Supporting All NFL Teams
Introduce a TeamRegistry and modify API routes:

/api/nfl/{teamId}/depth-chart/...

Store depth charts per team:

Map<String, Map<String, DepthChart>> (team -> positions -> players)

### Supporting Multiple Sports (MLB, NBA, NHL)
Introduce a domain hierarchy:

Sport -> League -> Team -> DepthChart

Load sport-specific positions from JSON:

positions/nfl.json

positions/mlb.json

positions/nba.json

### Persistence
Move from in-memory to:
- PostgreSQL
- Redis (ideal for fast lookup)
- DynamoDB

===============================================================


