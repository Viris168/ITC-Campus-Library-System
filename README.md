# ITC Campus Library System (Lab 07)

- **Name:** Sok Vireak
- **Tool:** PlantUML (`tools/plantuml.jar`)

## How to Render Diagrams

Render any `.puml` diagram to PNG using the bundled PlantUML JAR with the built-in Smetana layout engine (no Graphviz required):

```bash
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/hello.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/context.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-v1.puml
```

## Use Cases (Task 2)

Diagram: `diagrams/library-v1.puml` / `library-v1.png` (associations only).

| Id | Use case | Primary actor | Goal (one sentence) | Requirements |
|----|----------|---------------|---------------------|--------------|
| UC-01 | Borrow book | Member | Take a copy home on loan using the university card, if no fine above 10.00 blocks it. | R1, R4, R10 |
| UC-02 | Return book | Member | Hand back a borrowed copy so the loan is closed immediately. | R2 |
| UC-03 | Reserve book | Member | Hold a copy that is on loan and be notified when it is ready (held 3 days). | R3, R8 |
| UC-04 | Pay fine | Member | Settle an outstanding late-return fine online through CampusPay. | R4, R5 |
| UC-05 | Search catalogue | Member, Visitor | Find titles and see whether copies are available. | R9 |
| UC-06 | View my account | Member | See current loans, reservations and fines. | R9, R10 |
| UC-07 | Manage catalogue | Librarian | Add titles and copies, update details, withdraw damaged copies. | R6 |
| UC-08 | Extend loan | Librarian | Give a member more time on a loan, recording a reason. | R7 |
| UC-09 | Waive fine | Librarian | Cancel a member's fine, recording a reason. | R4, R7 |
| UC-10 | Send due-date reminders | (time-triggered, system) | Remind members by e-mail 2 days before a loan is due. | R8 |

Supporting actors: University IdP (UC-01, UC-06), CampusPay (UC-04), Mail relay (UC-03, UC-10).
Visitor has exactly one association (UC-05). Time stays internal (see `actors.md`), so UC-10 has a note instead of a Time actor.

Requirement coverage: R1 UC-01 · R2 UC-02 · R3 UC-03 · R4 UC-01, UC-04, UC-09 · R5 UC-04 · R6 UC-07 · R7 UC-08, UC-09 · R8 UC-03, UC-10 · R9 UC-05, UC-06 · R10 UC-01, UC-06.

## Repository Structure

- `actors.md` — Task 1: actors, boundary, and out-of-scope decisions
- `diagrams/` — PlantUML sources (`.puml`) and exported PNGs (`.png`)
- `specs/` — Task 4: use case specifications and Gherkin `.feature` files
- `traceability.md` — Task 5: requirements-to-use-cases traceability matrix
- `review.md` — Task 5: diagram review
