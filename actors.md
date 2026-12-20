# Actors and boundary - Campus Library System

## Candidates
| Noun from R1-R10 / Case Study | Actor / inside / not an actor | Reason |
|-------------------------------|-------------------------------|--------|
| Student | actor | Specializes **Member** (`Student --\|> Member`) to borrow, return, reserve, pay fines, view account, and request ILL loans (R1-R5, R9, R11). |
| Staff | actor | Specializes **Member** (`Staff --\|> Member`) for all member goals, and additionally submits purchase suggestions via `UC-12 Request purchase` (R1-R5, R9, R11; director interview / OQ-7). |
| Member | actor | Abstract/general primary role representing students and staff who authenticate with a university card (R1-R5, R8-R11). |
| Librarian | actor | Primary human role who manages the catalogue, extends loans, waives fines, and receives/returns ILL partner items (R6, R7, R12, R13). |
| Anonymous visitor | actor | Primary human role who searches the catalogue without authenticating (R9). |
| University identity provider (IdP) | actor | External supporting system (OpenID Connect) that authenticates university cards (R10). |
| CampusPay | actor | External supporting payment provider that collects fine payments online (R5). |
| University mail relay | actor | External supporting system that delivers notification e-mails sent by the library system (R8). |
| Partner library (via ILL Hub) | actor | *(Challenge / ILL subsystem)* External consortium system that acts as **supporting** actor when ITC borrows/tracks items (`UC-13`–`UC-15`, R11–R13) and **primary** actor when requesting campus copies (`UC-16`, R14). |
| Self-service kiosk | not an actor | Hardware/UI delivery channel through which Members interact with the system, not a role with independent goals (R1, R2). |
| Desk terminal | not an actor | Hardware/UI delivery channel used at the library desk, not an external actor (R1, R2). |
| University card | not an actor | Physical/digital identification token presented by a Member and verified via the IdP (R1, R10). |
| Time (scheduler) | not an actor | Internal clock/scheduled job trigger inside the system for 2-day reminders, 3-day hold expiry, and daily fines (R3, R4, R8). |
| Library director | not an actor | Project stakeholder/sponsor who stated requirements in interviews but does not operate the system directly. |
| Book / Title / Copy | inside | Domain entities tracked and managed in the system's catalogue (R1-R3, R6, R9). |
| Loan | inside | Core domain record created, extended, and closed inside the system (R1, R2, R4, R7, R9). |
| Reservation | inside | Core domain record managing holds and 3-day pickup windows inside the system (R3, R9). |
| Fine | inside | Core domain record and calculation rule (0.50/day, 10.00 borrowing cap) inside the system (R4, R5, R7, R9). |
| Catalogue | inside | Core searchable inventory module maintained inside the system (R6, R9). |
| Notification logic | inside | Business rules deciding when reminders, reservation notices, and fine alerts are composed (R8). |
| Database | inside | Internal persistence layer storing catalogue, loans, reservations, and fines. |

## Actors
| Id | Actor | Kind (person/system) | Primary / supporting | Goals or service | From |
|----|-------|----------------------|----------------------|------------------|------|
| A1 | Member (Student, Staff) | person | primary | Borrow and return books, reserve books, pay fines, search catalogue, view loans/reservations/fines, request ILL; `Staff` also suggests purchases (`UC-12`, OQ-7) | R1-R5, R8-R11 |
| A2 | Librarian | person | primary | Manage catalogue (add titles/copies, update details, withdraw damaged copies), extend loans, waive fines, receive/return partner ILL items | R6, R7, R12, R13 |
| A3 | Visitor (anonymous) | person | primary | Search the catalogue without logging in | R9 |
| A4 | University IdP | system | supporting | Authenticates university cards via OpenID Connect | R1, R10 |
| A5 | CampusPay | system | supporting | Collects online fine payments | R5 |
| A6 | Mail relay | system | supporting | Delivers notification e-mails (due-date reminders, reservation/ILL ready, fine issued) | R8 |
| A7 | Partner library (via ILL Hub) | system | primary & supporting | *(Challenge / ILL)* **Supporting:** fulfils ITC ILL requests, receipts, and returns (`UC-13`–`UC-15`); **Primary:** requests available campus copies (`UC-16`) | R11-R14 |

## Boundary: "Campus Library System"
Inside:
- **Catalogue management & search**: titles, physical copies, availability status, updates, and withdrawals.
- **Loans**: checkout validation (identity check, fine threshold <= 10.00), active loan tracking, returns, and librarian loan extensions.
- **Reservations**: queue/hold creation for on-loan books, 3-day hold window tracking, and pickup/expiry handling.
- **Fines**: automatic daily accrual (0.50/day overdue), borrowing block (> 10.00), payment status tracking, and librarian fine waivers with recorded reason.
- **Notifications logic**: determining when to trigger due-date reminders (2 days before due date), reservation-ready notices, and fine-issued notices, and formatting messages for the mail relay.
- **User interfaces & persistence**: kiosk/desk/web UIs and the internal database.

Out of scope (with reason):
1. **Managing university IdP accounts and passwords**: Authentication and credential lifecycle belong solely to the university's external IdP (R10 explicitly states the library never stores passwords).
2. **Refunds, card settlement, and payment disputes inside CampusPay**: Financial processing and merchant settlement are handled externally by CampusPay; the library system only initiates payment and records confirmation (R5).
3. **Purchasing and invoicing new books from publishers/vendors**: Acquisition budgets and procurement workflows are not part of R1-R10; librarians only add already-acquired titles and copies to the catalogue (R6).
4. **Delivering e-mail over SMTP and managing mailboxes**: Actual message routing, retries, and bounce handling are performed by the external university mail relay (R8).
5. **Physical book shelving, RFID/barcode hardware maintenance, and campus card issuance**: Physical operations and hardware maintenance sit outside software system boundaries.

## Key Boundary Decisions & Justifications
1. **Is the *self-service kiosk* an actor?**
   **No.** A self-service kiosk (like a desk terminal) is an input/output device and UI channel that belongs to the system's interface boundary. It has no goals of its own; the *Member* is the primary actor using the kiosk to borrow or return books. Treating hardware terminals as actors would clutter the model with UI channels instead of user roles.
2. **Is *Time* (the due-date reminder trigger) an actor?**
   **No (modelled as an internal scheduled trigger).** Although due-date reminders (2 days before due, R8), 3-day reservation expiries (R3), and daily overdue fine calculations (R4) depend on the passage of time, they are executed by an internal scheduler/cron job inside the Campus Library System rather than an external system or human user with an independent service contract. *(Note: Some UML conventions model `Time` as a supporting actor when strictly visualizing batch triggers, but keeping it internal keeps the context boundary focused on true external collaborators A1–A6.)*
3. **Is the *anonymous visitor* an actor?**
   **Yes (primary actor: `Visitor (anonymous)`).** Under R9, an unauthenticated user interacts directly with the system to achieve a specific goal (*Search catalogue*) without presenting a university card. Because their permissions and interactions differ from an authenticated `Member` (who can also view loans, reservations, and fines, and perform transactions), `Visitor (anonymous)` is a distinct primary actor.
