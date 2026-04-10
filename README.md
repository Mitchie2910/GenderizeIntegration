# GenderizeIntegration
This is a simple SpringBoot application that integrates with the Genderize API to predict gender based on names.

## Tech Stack
- Java 25
- Spring Boot 4.0.5
- Maven

## How to Run
### 1. Clone the repo
`git clone https://github.com/Mitchie2910/GenderizeIntegration.git`

### 2. Build the project
`mvn clean install`

### 3. Run the application
`mvn spring-boot:run`

## Endpoints

 1. `api/classify`

Example

`GET http://localhost:8080/api/gender?name=alex`

## Responses

### Success Response Format

```json
{
  "status": "success",
  "data": {
    "name": "Blaise",
    "gender": "male",
    "probability": 0.96,
    "sample_size": 8880,
    "processed_at": "2026-04-10T21:02:45.901968Z",
    "confident": true
  }
}

```

### Error Response Format

```json
{
  "status": "error",
  "message": "Bad Request"
}
```

