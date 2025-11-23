Ecommerce Project

By : Mohamed Mounib MADNAI
https://medmounibmadani.github.io/portfolio/


*Overview*

This project is an Ecommerce microservices application built with Java and Spring Boot. It follows a monorepo structure and includes multiple services:

Config – Spring Cloud Config server for centralized configuration.

Discovery – Service registry using Eureka.

Gateway – API Gateway for routing requests.

Infrastructure – Docker Compose files, scripts, and deployment-related resources.

###

*Prerequisites*

Java 17 JDK

Maven

Docker & Docker Compose

Git

###

*Setup Instructions*

1. Clone the Repository
2. Build the Services
3. Run the Application with Docker Compose

All services can be started using Docker Compose:

cd Infrastructure && docker-compose up --build

Ports exposed:

Discovery: 8761

Config: 8888

Gateway: 8070