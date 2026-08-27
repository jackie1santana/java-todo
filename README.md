# Todo API — Java Spring Boot

Backend REST API for a full-stack Todo application built with Java and Spring Boot.

This repository is the server-side application for the Angular Todo client.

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
```

## Related project

This backend is designed to be used together with the Angular Todo Client:
https://github.com/jackie1santana/angular-todo-app-client
