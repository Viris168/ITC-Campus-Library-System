# Diagram Review — Critique of `library-draft.puml`

## Reference: Six-Point Use Case Diagram Checklist (Slides)

1. **System boundary (`1`)**: Drawn as a solid rectangle named after the system under design; actors sit outside, use cases sit inside.
2. **Every use case is a user goal (`2`)**: Named as an active *verb + object* observable goal, never a UI widget step, database CRUD action, out-of-scope admin task, or bare noun.
3. **Actors are external roles only (`3`)**: External human roles or external systems (not individual people, hardware/UI channels, or internal components), placed **primary actors on the left** and **supporting actors on the right**.
4. **Relationships used sparingly with valid UML direction (`4`)**:
   - `<<include>>` points `base ..> included : <<include>>` (mandatory shared subfunction);
   - `<<extend>>` points `extension ..> base : <<extend>> [condition]` (optional/conditional behavior);
   - Generalization points `child --|> parent` (hollow triangle at the general parent);
   - No functional decomposition / step-sequencing chains; plain associations outnumber `<<include>>` + `<<extend>>`.
5. **Readable in ten seconds (`5`)**: 8–12 use cases on one diagram, clean layout with minimal crossings, and no orphaned (unconnected) use cases.
6. **IDs and full requirement traceability (`6`)**: Every use case carries a unique `UC-nn` identifier and together the diagram covers `R1`–`R10` without gold plating.

---

## Defects Found in `library-draft.puml`

| # | Mistake in `library-draft.puml` | Rule broken (slide checklist) | Concrete PlantUML Fix |
|---|----------------------------------|-------------------------------|-----------------------|
| **1** | **`Database` and `Kiosk` modelled as actors** (with `Database` drawn *inside* the box) | **Actors are external roles only (`3`)** and **boundary separates inside from outside (`1`)**: the database is internal persistence, and a self-service kiosk is a UI/hardware channel rather than an autonomous role. | Delete `actor Database` and `actor Kiosk`; connect primary role `Member -- UC01` and `Member -- UC02` directly across the boundary. |
| **2** | **`Bob (head librarian)` drawn as an actor** alongside `Librarian` | **Roles, not individual people/instances (`3`)**: Bob is a specific person who holds the `Librarian` role. | Delete `actor "Bob (head librarian)"`; keep a single role `actor "Librarian" as Librarian`. |
| **3** | **`Email Server` placed on the left** next to `Student` | **Primary actors left, supporting actors right (`3`)**: the mail server never initiates a goal; the library calls it to send notifications (`R8`). | Move to the right column as `actor "Mail relay" as MailRelay <<system>>` and wire `UC02 --- MailRelay` and `UC10 --- MailRelay`. |
| **4** | **Generalization triangle sits at `Student` on the line to `Staff`** (`Staff --|> Student`), while shared associations are duplicated/split | **Generalization triangle points to the parent (`4`)**: a Staff member is *not* a kind of Student; both specialize a common `Member` role. | Introduce `actor "Member" as Member` and point both children to it: `Student --\|> Member` and `Staff --\|> Member`; attach `UC01`–`UC06` once to `Member`. |
| **5** | **No named system boundary** — only a dashed box labelled `"Version 3"` | **System boundary named and drawn (`1`)**: `"Version 3"` is a release note, not a system scope boundary. | Wrap all use cases in a solid named boundary: `rectangle "Campus Library System" { ... }`. |
| **6** | **UI/physical micro-steps drawn as use cases (`Scan card`, `Click borrow`, `Print receipt`)** with `Borrow book ..> Scan card <<extend>>` | **Every use case is a user goal (`2`)** and **valid `<<extend>>` semantics (`4`)**: scanning a card, clicking a button, and printing a receipt are single scenario steps inside `UC-01`, and card presentation is mandatory (`R1`), not an optional extension pointing backwards. | Delete `Scan card`, `Click borrow`, and `Print receipt`; document them as steps in `specs/UC-01-borrow-book.md` and extract identity verification into `usecase "UC-11 Authenticate" as UC11`. |
| **7** | **Internal plumbing, non-goals, and a bare noun drawn as use cases (`Update loan table`, `Calculate fine`, `Send email`, `Backup database`, `Library`)** | **Every use case is a verb + object user goal (`2`)** and **traceability (`6`)**: SQL updates, arithmetic, and SMTP calls are internal steps; `Library` is the system noun; `Backup database` is unrequested ops gold plating outside `R1`–`R10`. | Delete all five ellipses (`Update loan table`, `Calculate fine`, `Send email`, `Backup database`, `Library`); handle fine calculation and e-mail notices inside `UC-02` (`5a`, `6a`) and `UC-10`. |
| **8** | **`Login` has `<<include>>` arrows pointing *to* every other use case** (including `Search`) | **`<<include>>` points `base ..> included` (`4`)**, **goal level (`2`)**, and **`R9` anonymous search (`6`)**: arrows are backwards (saying signing in executes borrowing, returning, managing catalogue, etc.!), and `Search catalogue` must work anonymously without login (`R9`). | Replace `Login` with `usecase "UC-11 Authenticate" as UC11`, connect `UC11 -- IdP`, and point only member-authenticated use cases to it: `UC01 ..> UC11 : <<include>>` (`UC02`, `UC03`, `UC04`, `UC06`, `UC12`), omitting `UC05`. |
| **9** | **Chained `<<include>>` pipeline (`Pay fine ..> Calculate fine ..> Update loan table ..> Send email`)** used to depict execution order | **No functional decomposition (`4`)**: use case diagrams show *who wants what*, never procedural step sequencing (which belongs in scenario prose or an activity/sequence diagram). | Collapse the four-ellipse chain into one goal `usecase "UC-04 Pay fine" as UC04` with `Member -- UC04`, `UC04 ..> UC11 : <<include>>`, and `UC04 --- CampusPay`. |
| **10** | **`Return book ..> Pay fine <<include>>`** forces every return to pay a fine | **`<<include>>` vs. `<<extend>>` (`4`)** and **`R2`/`R4` (`6`)**: most returns are on time, and `R2` requires closing the loan immediately without blocking on payment; paying an overdue fine at return time is conditional and optional. | Reverse and change to conditional `<<extend>>`: `UC04 .> UC02 : <<extend>>\n[fine outstanding]` with `note bottom of UC02 : extension points\nfine outstanding (step 5)`. |
| **11** | **`Search` is an orphan ellipse connected to nobody** | **Readable and connected (`5`)** and **`R9` (`6`)**: every base use case must interact with at least one actor. | Declare `usecase "UC-05 Search catalogue" as UC05` and add `Visitor -- UC05` and `Member -- UC05`. |
| **12** | **14 ellipses, 21 dependency arrows, no `UC-nn` IDs, and missing `R3`/`R5`/`R7`/`R8`/`R9`/`R10` goals & external systems** | **Readable in ten seconds (`5`)** and **IDs & requirement coverage (`6`)**: dependency arrows outnumber associations, ellipses lack `UC-nn` IDs, and `Reserve book`, `View my account`, `Extend loan`, `Waive fine`, `Send due-date reminders`, `University IdP`, and `CampusPay` are completely missing. | Label all 12 goal-level use cases `"UC-01 Borrow book"` … `"UC-12 Request purchase"`, add `IdP` and `CampusPay` on the right, and keep 15 plain associations > 7 `<<include>>`/`<<extend>>` arrows. |

---

## Summary Comparison (`library-draft` vs. `library-final`)

| Metric | `library-draft.puml` (Flawed) | `diagrams/library-final.puml` (Clean) |
|--------|-------------------------------|---------------------------------------|
| Boundary | Dashed `"Version 3"` box; `Database` inside | Solid `rectangle "Campus Library System"` |
| Actors | `Database`, `Kiosk`, `Bob`, misplaced `Email Server`, backwards `Staff --\|> Student` | Left: `Visitor`, `Student --\|> Member`, `Staff --\|> Member`, `Librarian`; Right: `University IdP`, `CampusPay`, `Mail relay` |
| Use cases | 14 (mostly UI clicks, DB ops, and bare noun `Library`; 0 IDs) | 12 user-goal/subfunction use cases (`UC-01`–`UC-12`), every ellipse displaying its `UC-nn` ID |
| Arrow balance | 21 arrows dominated by backwards/chained `<<include>>` | 15 plain associations > 7 dependencies (6 `<<include>>` + 1 `<<extend>>`) + 2 actor generalizations |
| `R1`–`R10` coverage | Partial (`R3`, `R5`, `R7`, `R8` reminders, `R9` account, `R10` IdP missing; `R9` search broken) | 100% of `R1`–`R10` covered (verified in `traceability.md`) |
