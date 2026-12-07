# Book API — Spring Boot + H2
A local starter application with a working Book CRUD REST API. No external database, deployment or domain required. This project uses Spring Boot 3.5.16 for a familiar Spring 3 learning environment; it is for local training, not public production deployment.

```sh
mvn test
mvn spring-boot:run
```
Open http://localhost:8080/ for a basic form, or use curl/Postman/IDE HTTP client. Stop with Ctrl+C. H2 is in-memory and resets when the app stops.
```sh
curl http://localhost:8080/api/books
curl -H "Content-Type: application/json" -d '{"title":"Java","description":"An introduction"}' http://localhost:8080/api/books
```
PowerShell users can use curl.exe or Invoke-RestMethod. If port 8080 is occupied use `mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081`.

## Tasks — increasing difficulty
- [REST 01](tasks/task-01-book-student.md): add studentId to book responses.
- [REST 02](tasks/task-02-student-get.md): GET student metadata.
- [REST 03](tasks/task-03-student-post.md): POST JSON and log it.
- [REST 04](tasks/task-04-book-isbn.md): add persisted ISBN and update the browser form.
- [REST 05](tasks/task-05-author.md): Author entity, repository and endpoints.
- [REST 06](tasks/task-06-relation.md): one author to many books.

Do as many as you can. A separate commit per task, one final PR for the entire student branch. Do not change tests. Run `mvn -P exercises test` to see all acceptance tests; individual methods can be run with e.g. `mvn -P exercises -Dtest=RestExerciseTest#task02StudentGet test`. For grading, the instructor may pass `-DstudentId=YOUR-LOGIN`. No real personal identifiers or personal data in this public project; use synthetic example names. See [submission rules](../../SUBMISSION.md).
