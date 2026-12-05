# Spring Boot AI Chat

A simple Spring Boot application that sends chat messages to a local Ollama model.

## Prerequisites

- Java 17+
- Maven 3.9+
- Ollama

## Run

```powershell
ollama pull llama3.2
ollama serve
mvn spring-boot:run
```

## Test

```powershell
Invoke-RestMethod -Method Post `
  -Uri http://localhost:8080/api/chat `
  -ContentType "application/json" `
  -Body '{"message":"Explain Spring Boot in one sentence"}'
```
