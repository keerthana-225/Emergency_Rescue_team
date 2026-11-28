# SOA Emergency Rescue

Spring Boot microservices for emergency incidents, resources, responder assignments, JWT authentication, and Eureka service discovery. This setup runs locally from VS Code, uses a locally installed PostgreSQL server managed through pgAdmin, and can be tested with the REST Client extension.

## Prerequisites

- JDK 25 (the Maven projects declare Java 25)
- VS Code extensions: **Extension Pack for Java**, **Spring Boot Extension Pack**, and **REST Client**
- PostgreSQL server installed and running on `localhost:5432`
- pgAdmin connected to that PostgreSQL server

> pgAdmin is the database administration UI; it does not run the PostgreSQL server. Start the PostgreSQL Windows service before launching the application.

## Create the PostgreSQL databases

In pgAdmin, connect to your local PostgreSQL server and create these four databases:

- `auth_db`
- `incident_db`
- `resource_db`
- `response_db`

You can create each database by right-clicking **Databases → Create → Database**. Or open pgAdmin's Query Tool while connected to the maintenance database (usually `postgres`) and run each statement separately from [database/create-databases.sql](database/create-databases.sql).

The local Spring Boot launch settings assume:

- PostgreSQL host/port: `localhost:5432`
- PostgreSQL username: `postgres`
- PostgreSQL password: `postgres`

If your PostgreSQL username or password differs, update `DB_USER` and `DB_PASSWORD` in [.vscode/launch.json](.vscode/launch.json) before starting the services. The services create/update their own tables using Hibernate.

## Start the application in VS Code

1. Open the project root folder (the folder containing the root `pom.xml`) in VS Code. This is a Maven multi-module workspace: the root POM imports all six Spring Boot applications together. They are separate services, so all six must be running for the full gateway-based demo.
2. Set `JAVA_HOME` to your JDK 25 installation. In a VS Code PowerShell terminal:

   ```powershell
   $env:JAVA_HOME = 'C:\Program Files\Java\jdk-25.0.3'
   $env:Path = "$env:JAVA_HOME\bin;$env:Path"
   java -version
   ```

3. If prompted, install the recommended extensions. Wait for the Java extension to finish importing all Maven projects; the six services should appear in the Spring Boot Dashboard.
4. Open **Run and Debug** and launch the projects in this order:
   1. **Eureka Server** — `http://localhost:9000`
   2. **Auth Service** — port `8084`
   3. **Incident Service** — port `8081`
   4. **Resource Service** — port `8082`
   5. **Response Service** — port `8083`
   6. **API Gateway** — port `8080`

   The corresponding launch configurations are in [.vscode/launch.json](.vscode/launch.json). Keep each service's VS Code terminal/debug session running. When started, services register with Eureka; see the registry at <http://localhost:9000>.

5. Check the gateway health endpoint in a browser or terminal:

   ```powershell
   Invoke-RestMethod http://localhost:8080/actuator/health
   ```

If a service does not start, check its VS Code Debug Console for the first error. `Connection refused` to port 5432 means PostgreSQL is not running; `password authentication failed` means the PostgreSQL credentials in `.vscode/launch.json` do not match the local server.

You can also build and test the complete workspace with **Terminal → Run Build Task → Build and test all services**. This uses the Maven wrapper bundled with `incident-service` and the root aggregator POM. No global Maven installation is needed.

To run tests for one module, open a terminal at the project root and run:

```powershell
.\incident-service\mvnw.cmd -f .\pom.xml -pl response-service -am test
```

Replace `response-service` with `authservice`, `incident-service`, `resource-service`, `gateway`, or `eureka-server` as needed. The automated tests use isolated in-memory H2 databases and do not require PostgreSQL or Eureka.

## Test APIs with REST Client

Open [requests/emergency-api.http](requests/emergency-api.http). Use **Send Request** above each request in order:

1. Register a user.
2. Log in; the following protected requests use the returned token.
3. Create and list an incident, resource, and responder assignment.
4. Try requests without a token to confirm protected endpoints return `401`.

The REST Client file targets the API Gateway at `http://localhost:8080`. It also includes health-check requests for the gateway and Eureka. Use unique usernames when repeating registration.

## API routes

| Method | Path | Purpose |
|---|---|---|
| `POST` | `/auth/register` | Register a responder |
| `POST` | `/auth/login` | Obtain a JWT |
| `POST`, `GET` | `/incidents` | Create or list incidents |
| `GET` | `/incidents/{id}` | Fetch an incident |
| `PUT` | `/incidents/{id}/status?status=...` | Update incident status |
| `POST` | `/resources` | Add a resource |
| `GET` | `/resources/available` | List available resources |
| `PUT` | `/resources/{id}/allocate` | Allocate a resource |
| `POST`, `GET` | `/responses` | Assign or list responders |
| `GET` | `/responses/incident/{incidentId}` | List responses for an incident |
| `PUT` | `/responses/{id}/status?status=...` | Update response status |

Protected requests require `Authorization: Bearer <JWT>`. The shared JWT key in the VS Code launch settings is for local development only; set a unique secret outside the local demo environment.
