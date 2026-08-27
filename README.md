# Todo API — Java Spring Boot

Backend REST API for a simple full-stack Todo CRUD application built with Java and Spring Boot.

The purpose of this project is to demonstrate that I can build and connect a frontend and backend application from scratch, wire up HTTP requests between them, and handle a basic CRUD-style application flow.

The application does **not** use a real database. Todo data is sourced from JSONPlaceholder for demonstration purposes.

## AI note

The application code was written from scratch without AI assistance. The only AI-generated content in this repository is this README.

## Connected frontend

Angular client repository:
https://github.com/jackie1santana/angular-todo-app-client

Local Angular app:
`http://localhost:4200`

## Local API

Spring Boot runs locally at:
`http://localhost:8080`

Todo API route:
`http://localhost:8080/api/v1/todos`

## Architecture

```text
Angular Todo Client
http://localhost:4200
        |
        | HTTP
        v
Spring Boot Todo API
http://localhost:8080/api/v1/todos
        |
        v
JSONPlaceholder Todo Data
```

## Related project

This backend is designed to be used together with the Angular Todo Client:
https://github.com/jackie1santana/angular-todo-app-client
