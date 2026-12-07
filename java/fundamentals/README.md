# Java fundamentals — individual work
Each task is a separate Maven module. Read its README, inspect its tests, implement its TODOs, and commit. No Spring or database is required.
1. [Student card](task-01-student/README.md) — interfaces, class, constructor.
2. [Inheritance](task-02-inheritance/README.md) — inheritance, override, encapsulation.
3. [List](task-03-list/README.md) — List, filtering and defensive copies.
4. [Map CRUD](task-04-map/README.md) — Map, create/read/update/delete.
5. [Generics](task-05-generics/README.md) — generic types and Optional.

From this directory:
```sh
mvn test
mvn -P exercises -fae test
mvn -pl task-01-student -P exercises test
```
The first command checks the baseline build and smoke tests; the second runs all exercise tests and continues with independent modules after failures. Initially exercise tests fail intentionally. Run one task at a time; pass as many tests as you can without modifying instructor tests. If an exercise is incomplete, leave the TODO and keep the code compilable.

For identity verification the instructor may run with `-DstudentId=YOUR-LOGIN`. Without it, the identity test checks only that a non-placeholder public login is returned.
