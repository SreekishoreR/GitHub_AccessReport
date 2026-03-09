![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-blue)

# GitHub Access Report API

A Spring Boot REST API that generates an access report for GitHub repositories in an organization.  
The API fetches all repositories of an organization and lists which users have access to each repository.

---

## Tech Stack

- Java 21
- Spring Boot
- REST API
- GitHub REST API
- Jackson (JSON Parsing)
- Maven

---

## Project Architecture

Controller → Service → Client

- **Controller** : Handles API requests
- **Service** : Contains business logic
- **Client** : Calls GitHub API

---

## API Endpoint
## Testing the API
You can test the API using Postman or cURL.

### Using Browser
http://localhost:8080/access-report?org=spring-projects

### Using Postman
Method: GET
http://localhost:8080/access-report?org=spring-projects

## How to run
1. Clone the Repo,
-> git clone https://github.com/SreekishoreR/GitHub_AccessReport.git
2. Navigate to project folder,
-> cd github-access
3. Run the application,
4. Test API in Browser/Postman,
-> http://localhost:8080/access-report?org=spring-projects

## Author
**R.Sreekishore** 
