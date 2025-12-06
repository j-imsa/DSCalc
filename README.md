# DS Calc: Container-Based Calculator System

A simple, containerized calculator application built with Spring MVC, Jakarta EE, and Java 21.

## Features

The system supports 4 core operations:
*   **Sum**: Addition of numbers.
*   **Min**: Subtraction (Minus).
*   **Divide**: Division of numbers.
*   **Times**: Multiplication.

## Tech Stack

*   **Language**: Java 21
*   **Framework**: Spring MVC
*   **Imports**: Jakarta EE
*   **Utilities**: Lombok
*   **Build Tool**: Maven
*   **Containerization**: Docker & Docker Compose

## Getting Started

### Prerequisites

*   Docker
*   Docker Compose

### Running the Application

1.  Clone the repository.
2.  Run the following command to build and start the system:
    ```bash
    docker-compose up --build
    ```
3.  The application will be accessible at `http://localhost:8080`.

## API Usage

*   `GET /calc/sum?a=10&b=5` -> Result: 15
*   `GET /calc/min?a=10&b=5` -> Result: 5
*   `GET /calc/divide?a=10&b=5` -> Result: 2
*   `GET /calc/times?a=10&b=5` -> Result: 50

- **Postman:**
    - [Link](https://www.postman.com/)
    - Collection: [DSCalc.postman_collection.json](DSCalc.postman_collection.json)
