# Todo Batch CSV Import

Spring Boot API that reads Todo rows from a CSV file and saves rows concurrently using `CompletableFuture`.

## Requirements
- Java 17+
- Maven

## Run
```bash
mvn spring-boot:run
```

## CSV format
```csv
title,completed
Read Java notes,false
Submit assignment,true
```

## Import
```bash
curl -X POST -F "file=@sample-todos.csv" http://localhost:8080/api/todos/import
```

- `GET /api/todos` lists saved items.
- `POST /api/todos` creates one item.
- `POST /api/todos/import` imports a CSV and returns a summary with errors.

The application uses an in-memory H2 database, so data resets after restart.
