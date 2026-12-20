# ITC Campus Library System (Lab 07)

- **Name:** Sok Vireak
- **Tool:** PlantUML (`tools/plantuml.jar`)

## How to Render Diagrams

First download PlantUML (excluded from Git to keep the repository small):

```bash
mkdir -p tools
curl -L -o tools/plantuml.jar https://github.com/plantuml/plantuml/releases/latest/download/plantuml.jar
```

Render any `.puml` diagram to PNG using the bundled Smetana layout engine (no Graphviz required):

```bash
# Validate all diagrams
java -jar tools/plantuml.jar -checkonly diagrams/*.puml

# Render individual diagrams (or pass diagrams/*.puml)
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/hello.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/context.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-v1.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-v2.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/library-final.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/ill.puml
java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/packages.puml
```

## Run JUnit 6 Test Plan Skeleton (Challenge)

Each use case (`UC-01`–`UC-16`) has a tagged JUnit 6 skeleton class under `src/test/java/edu/itc/library/usecases/`. All test bodies intentionally call `fail("not implemented")` (with `RequestPurchaseTest` marked `@Disabled("Pending OQ-7")`):

```bash
./mvnw -q test -Dgroups=UC-01
./mvnw -q test -Dgroups=UC-13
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

## Include, Extend and Generalization (Task 3)

Diagram: `diagrams/library-v2.puml` / `library-v2.png`, refactored from `library-v1`.

New use cases:

| Id | Use case | Primary actor | Goal (one sentence) | Requirements |
|----|----------|---------------|---------------------|--------------|
| UC-11 | Authenticate | (subfunction, included) | Confirm the Member's identity from the university card through the University IdP; the library stores no password. | R1, R10 |
| UC-12 | Request purchase | Staff | Suggest a title for the library to buy (director interview: "staff may suggest titles to buy"). | - (interview; open question for Task 5) |

Changes from v1:

- **Authenticate (UC-11)** is included by every use case that needs a member identity (UC-01, UC-02, UC-03, UC-04, UC-06, UC-12). The University IdP is now associated with UC-11 only, not with UC-01 and UC-06. Search catalogue (UC-05) does not include it, because anonymous visitors can search (R9).
- **Pay fine (UC-04)** extends Return book (UC-02) at the extension point `fine outstanding` (step 5 of the UC-02 spec), under the condition `[fine outstanding]`. The Member still has a direct association with UC-04, so a fine can be paid at any time.
- **Student and Staff** specialise **Member**. Use cases UC-01 to UC-06 stay on Member, so both children inherit them. Only Staff can use UC-12 Request purchase.
- **Mail relay** is now also associated with UC-02: a late return sends the "fine issued" e-mail, and a return of a reserved book sends the "reservation ready" e-mail (R8, UC-02 spec extensions 5a and 6a).

### Justification table

| Relationship | From -> To | Reason | Alternative considered |
|--------------|------------|--------|------------------------|
| include | UC-01, UC-02, UC-03, UC-04, UC-06, UC-12 -> UC-11 Authenticate | R10: each of these needs the Member's identity, every time, with the same steps (present card, IdP check). Writing them once keeps the IdP behind a single use case. | Copy the authentication steps into six specs (duplication), or keep the IdP associated with every base use case (6 lines to IdP, and v1 already forgot UC-02, UC-03 and UC-04). |
| extend | UC-04 Pay fine -> UC-02 Return book `[fine outstanding]`, extension point `fine outstanding` | R4: only a late return creates a fine, and paying right away is optional. Return book is complete and correct without it and does not need to know about payment. | `UC-02 ..> UC-04 <<include>>`: wrong, because not every return has a fine and a return must never wait for a payment (R2). |
| generalization | Student --\|> Member, Staff --\|> Member | Students and staff share all member goals (R1-R5, R9), so the associations stay on Member once. Staff adds a goal of its own, UC-12 Request purchase. | Two unrelated actors Student and Staff, each with its own six associations (12 lines instead of 6 + 1). Also considered keeping one Member actor as in v1, but then there is no place for the staff-only goal. |
| REJECTED generalization | Pay fine online (CampusPay) / Pay fine at the desk (cash, recorded by a Librarian) --\|> Pay fine | R5 says fines are paid online through CampusPay; cash at the desk is not a requirement (open question OQ-5 in the UC-04 spec). Even if it is added, both variants share the goal and every step except the payment step, so an extension of UC-04 is enough. A generalization would add two ellipses for one different step. | Kept as one use case. If OQ-5 is answered yes, it becomes an extension of UC-04 step 6 ("Member pays cash; Librarian records it"). |
| REJECTED include | UC-07, UC-08, UC-09 (Librarian) -> UC-11 Authenticate | R10 only talks about *member* identity. How librarians sign in is not stated in R1-R10, and adding three more include arrows would make the diagram harder to read. | Open question for the product owner (Task 5): do librarians also sign in through the IdP? If yes, add the three includes. |
| REJECTED generalization | Member --\|> Visitor | A Member can do everything a Visitor can (search), so the generalization would be correct. It saves only one line (Member -- UC-05), and it reads badly ("a member is an anonymous visitor"). | Kept both actors associated with UC-05 directly. |

### Counts in library-v2

| Element | Count |
|---------|-------|
| Use cases | 12 (UC-01 ... UC-12) |
| Associations | 16 (11 primary-actor + 5 supporting-actor) |
| «include» | 6 |
| «extend» | 1 |
| Generalization | 2 |

Associations (16) still outnumber includes and extends (7).

## Traceability, Review and Final Diagram (Task 5)

Artifacts: `traceability.md`, `review.md`, and `diagrams/library-final.puml` / `library-final.png` (refined from `library-v2`).

Changes from `library-v2` to `library-final`:

- **Visible `UC-nn` IDs in every ellipse:** updated labels from `"Borrow book"` to `"UC-01\nBorrow book"` (all 12 use cases `UC-01`–`UC-12`).
- **Removed obsolete `UC03 --- MailRelay`:** forward traceability (`R8` in `traceability.md`) confirmed that the *"reservation ready"* e-mail fires on return in `UC-02` step `6a.2`, not when placing a reservation in `UC-03`.
- **Scheduler and open-question notes:** kept `«time»` internal on `UC-10 Send due-date reminders` (noting 3-day hold expiry `OQ-8`) and added a `provisional (OQ-7)` note on `UC-12 Request purchase` until promoted to `R11` or dropped.

### Counts in `library-final`

| Element | Count |
|---------|-------|
| Use cases | 12 (`UC-01` ... `UC-12`) |
| Associations | 15 (11 primary-actor + 4 supporting-actor) |
| `«include»` | 6 (`UC-01`, `UC-02`, `UC-03`, `UC-04`, `UC-06`, `UC-12` → `UC-11`) |
| `«extend»` | 1 (`UC-04` → `UC-02` `[fine outstanding]`) |
| Generalization | 2 (`Student`, `Staff` → `Member`) |

Associations (15) outnumber `«include»` and `«extend»` arrows (7).

### Six-Point Use Case Diagram Checklist (`diagrams/library-final.puml`)

- [x] **1. System boundary:** Solid `rectangle "Campus Library System"` encloses all 12 use cases; all human and external system actors sit outside.
- [x] **2. Every use case is a user goal:** Active *verb + object* goals (plus extracted subfunction `UC-11 Authenticate`); no UI micro-steps, DB CRUD operations, or bare nouns.
- [x] **3. Actors are external roles only:** Roles, not individuals or devices (`Database`, `Kiosk`, and `Bob` excluded); primary actors (`Visitor`, `Student`, `Member`, `Staff`, `Librarian`) on the left, supporting systems (`University IdP`, `CampusPay`, `Mail relay`) on the right.
- [x] **4. Relationships used sparingly with valid UML direction:** `«include»` points `base ..> included`, `«extend»` points `extension ..> base [condition]`, generalization triangle points `child --|> parent`, no decomposition chains, and associations (15) outnumber dependencies (7).
- [x] **5. Readable in ten seconds:** 12 use cases (within 8–12), no orphan ellipses, clean Smetana PNG rendering, and `-checkonly` passes with exit code `0`.
- [x] **6. IDs and full requirement traceability:** Every ellipse displays its `UC-01`–`UC-12` ID; `R1`–`R10` trace to use cases and planned JUnit 6 tests in `traceability.md`, with findings resolved via fixes and `OQ-1`–`OQ-11`.

## Repository Structure

- `actors.md` — Task 1: actors (`A1`–`A6` core, plus `A7` for Challenge ILL), boundary, and out-of-scope decisions
- `diagrams/` — PlantUML sources (`.puml`) and exported PNGs (`.png`): `hello`, `context`, `library-v1`, `library-v2`, `library-final`, plus Challenge `ill` and `packages`
- `specs/` — Task 4: core use case specifications (`UC-01`, `UC-02`, `UC-04`) and `UC-01-borrow-book.feature`, plus Challenge ILL specifications (`UC-13`–`UC-16`)
- `traceability.md` — Task 5 (+ Challenge): `R1`–`R14` × `UC-01`–`UC-16` traceability matrix, findings, and `OQ-1`–`OQ-15`
- `review.md` — Task 5: critique of `library-draft.puml`
- `docs/scope.md` — Challenge: two-page consortium ILL & campus library scope document
- `pom.xml`, `mvnw`, `src/test/java/edu/itc/library/usecases/` — Challenge: Maven + Spring Boot 4.1.1 / JUnit 6 tagged test plan skeleton (`UC-01`–`UC-16`)
