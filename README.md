# JSONPlaceholder API Automation

Automated API tests for the `https://jsonplaceholder.typicode.com` service.  
The project focuses on testing the `/posts` endpoint using Java, REST-assured and Cucumber.

## Tech Stack
- Java (JDK 20)
- Maven
- Cucumber (BDD)
- REST-assured
- TestNG

## Tested Endpoints (/posts)
- GET /posts – retrieve all posts
- GET /posts/{id} – retrieve a post by ID
- POST /posts – create a new post
- PUT /posts/{id} – update an existing post
- PATCH /posts/{id} – partial update
- DELETE /posts/{id} – delete a post

## Setup Instructions
1. Install Java JDK 20 or newer.
2. Install Maven.
3. Clone this repository.

## How to Run the Tests
- In IntelliJ IDEA, right-click on `TestNgCucumberRunner.java` and select Run.
- Or run in terminal:
  ```
  mvn test
  ```

## Project Structure
- `src/test/resources/features` – Gherkin feature file
- `src/test/java/.../stepdefinitions` – Cucumber step definitions
- `src/test/java/.../testrunners` – TestNG Cucumber runner
- `pom.xml` – dependencies and build configuration

## Notes
- JSON serialization is handled by Jackson Databind (required by REST-assured).
- The DELETE endpoint returns an empty JSON object `{}`, which is handled in the corresponding test assertion.