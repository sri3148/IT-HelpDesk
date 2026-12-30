# IT HelpDesk Pro

## Run
1. Install JDK 17+, Maven and MySQL 8. Start MySQL.
2. Set your MySQL root password: `set DB_PASSWORD=yourpassword` (Mac/Linux: `export DB_PASSWORD=yourpassword`)
3. `mvn spring-boot:run`
4. Open http://localhost:8080 (database and tables are created automatically)

## API
- GET /api/incidents?status=PENDING
- POST /api/incidents
- PATCH /api/incidents/{id}/status

## Explain it like this
Flow: browser (fetch) -> Controller -> Service -> Repository (JPA) -> MySQL

Tables: users (1) -> (many) incidents (1) -> (many) resolution_history

## Likely questions
- **Why a service layer?** Keeps business logic and transactions out of the controller.
- **What does @Transactional do?** The changes succeed or roll back together. A changed entity is saved at commit, so changeStatus needs no save() call.
- **How are categories and priority stored?** As enums saved as strings, so reordering them does not corrupt data.
- **Status rules?** Pending -> In progress or Resolved; Resolved is final. (In progress cannot go back to Pending from the screen, but the API allows it.)
- **How is input checked?** @Valid on request records; the page uses textContent to prevent XSS.
- **What would you improve?** Login and roles (Spring Security), pagination, assigning tickets to technicians, tests.

Note: there is no login. Anyone using the page can change any ticket.
