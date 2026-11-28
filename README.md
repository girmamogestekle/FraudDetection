# FraudDetection
# FraudDetection

A Spring Boot project providing the foundational structure for a fraud detection system.

## Technology Stack

- Java 17
- Spring Boot 4.2.0
- Gradle 9.9.2 (Groovy DSL)
- JUnit Platform
- Git and GitHub

## Project Version

`0.0.1-SNAPSHOT`

## Prerequisites

- Java Development Kit (JDK) 17
- Git
- Internet connection for initial dependency downloads

A separate Gradle installation is not required because the project includes the Gradle Wrapper.

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/girmamogestekle/FraudDetection.git
cd FraudDetection
```

### Build the Application

```bash
./gradlew build
```

### Run Tests

```bash
./gradlew test
```

### Run the Application

```bash
./gradlew bootRun
```

Alternatively, run the packaged application after building:

```bash
java -jar build/libs/fraud-detection-0.0.1-SNAPSHOT.jar
```

The initial application is a minimal Spring Boot scaffold without a web server. It starts successfully and exits normally.

## Project Structure

```text
src/
├── main/
│   ├── java/com/frauddetection/
│   │   ├── FraudDetectionApplication.java
│   │   ├── controller/
│   │   ├── application/
│   │   ├── domain/
│   │   └── infrastructure/
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/frauddetection/
```

## Architecture

- **Controller:** Handles incoming requests and external interfaces.
- **Application:** Coordinates application use cases and workflows.
- **Domain:** Contains core business entities and business rules.
- **Infrastructure:** Provides technical implementations and external system integrations.

## Development Status

The initial Spring Boot scaffold has been configured, built, tested, and executed locally. No additional dependencies have been introduced beyond the default generated configuration.

## License

See the LICENSE file for details.
