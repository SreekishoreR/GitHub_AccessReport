# GitHub Access Report API

This project is a Spring Boot application that generates an aggregated report showing which users have access to which repositories in a GitHub organization.

## Features

- Authenticate with GitHub using a Personal Access Token
- Retrieve repositories for a given organization
- Retrieve contributors for each repository
- Generate a mapping of users to repositories
- Expose a REST API endpoint to fetch the report

## API Endpoint

GET /access-report?org=<organization>

Example:

http://localhost:8080/access-report?org=spring-projects

## Example Response

{
  "user1": ["repo1", "repo2"],
  "user2": ["repo3"]
}

## How to Run

1. Clone the repository
2. Add your GitHub token in `application.properties`
   (github.token=YOUR_GITHUB_TOKEN)
3. Run the Spring Boot application
4. Access the API using the endpoint

## Technologies Used

- Java
- Spring Boot
- Maven
- GitHub REST API