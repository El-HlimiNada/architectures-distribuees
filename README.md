# Distributed Architectures – Lab projects

Practical work for the **Distributed Architectures** course: multi-agent systems with **JADE**, classic distributed algorithms (mutual exclusion, logical clocks, leader election, fault tolerance) and containerised deployment with **Docker** and **Docker Compose**.

**Stack:** Java 17 · JADE · Spring Boot 3 · Spring Data JPA · PostgreSQL · Maven · Docker · Docker Compose

## Projects

| Folder | Topic | What it does |
|---|---|---|
| [`projet1-docker-hello`](projet1-docker-hello) | Docker basics | Java/Maven app packaged in a Docker image (`eclipse-temurin:17`) |
| [`prjt3-archi`](prjt3-archi) | Shared resource (JADE) | A `ResourceAgent` answers `RESERVE` requests with `ACCEPTED` or `REFUSED` (ACL messages) |
| [`projet4-archi`](projet4-archi) | FIFO mutual exclusion | `FIFOResourceAgent` puts the requests of several `StudentAgent`s in a queue and serves them in order |
| [`projet5-archi`](projet5-archi) | Lamport logical clocks | Each `LamportAgent` keeps a local clock and updates it with `max(local, received) + 1` on every message |
| [`projet6-archi`](projet6-archi) | Leader election | Three `CoordinatorAgent`s exchange their IDs; the highest ID becomes leader and informs the others |
| [`projet7-TolerencePannes`](projet7-TolerencePannes) | Fault tolerance | `MainAgent` sends a heartbeat (`PING`) every 2 s; `BackupAgent` takes over when no ping arrives within 4 s |
| [`projet-8`](projet-8) | Cloud & deployment | Several instances of the same image started with Docker Compose on different ports |
| [`students-api`](students-api) | REST API + database | Spring Boot CRUD API for students (`/api/students`) with PostgreSQL, multi-stage Dockerfile and Docker Compose |

## Run

**JADE projects** (`prjt3` to `projet7`): open the folder in IntelliJ IDEA, add `lib/jade.jar` to the classpath and run the `MainContainer` (or `Main`) class.

**students-api** (needs Docker):

```bash
cd students-api
docker compose up --build
```

Then test the API:

```bash
curl http://localhost:8080/api/students
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"nom":"Alami","prenom":"Sara","email":"sara@example.com","age":21}'
```

| Method | URL | Action |
|---|---|---|
| GET | `/api/students` | list all students |
| GET | `/api/students/{id}` | get one student |
| POST | `/api/students` | create a student |
| PUT | `/api/students/{id}` | update a student |
| DELETE | `/api/students/{id}` | delete a student |

> The database password in `docker-compose.yml` is a local development value only.

## Author

[Nada El Hlimi](https://github.com/El-HlimiNada)
