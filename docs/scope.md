# Project Scope Document — ITC Campus Library System & Consortium ILL

- **Prepared for:** Library Director & Regional Library Consortium Working Group
- **System under design:** `Campus Library System` (`UC-01`–`UC-16`, covering `R1`–`R14`)
- **Packages:** `Circulation`, `Catalogue`, `Payments`, `Notifications`, `Inter-library loans`

---

## 1. Purpose and Business Goals

The ITC Campus Library serves approximately 6,000 students and 400 staff across two campus buildings on manual spreadsheets and paper card files. Simultaneously, the university is joining a regional inter-library loan (ILL) consortium connected through the **ILL Hub API**. This document defines the functional boundary, actors, prioritized use cases (`UC-01`–`UC-16`), exclusions, dependencies, and owned open questions for the new **Campus Library System**.

Every capability maps directly to user-goal use cases:

1. **Self-service campus circulation (`UC-01`, `UC-02`, `UC-11`):** Enable students and staff to borrow (`R1`) and immediately close returned loans (`R2`) at desk terminals and self-service kiosks using university cards verified by the University IdP without storing passwords (`R10`).
2. **Self-service discovery, holds, and proactive notifications (`UC-03`, `UC-05`, `UC-06`, `UC-10`):** Let visitors and members search availability (`R9`), view personal accounts (`UC-06`), place 3-day pickup reservations on checked-out titles (`R3`), and receive automated due-date, reservation-ready, and fine notices (`R8`) to eliminate routine status phone calls.
3. **Automated fine governance and online settlement (`UC-04`, `UC-09`):** Enforce the `0.50`/day overdue rate and `10.00` borrowing block (`R4`), online fine collection via CampusPay (`R5`), and audited librarian waivers (`R7`).
4. **Librarian-owned catalogue and exception control (`UC-07`, `UC-08`, `UC-12`):** Empower librarians to maintain titles, copies, and damaged withdrawals (`R6`), grant reasoned loan extensions (`R7`), and capture staff purchase suggestions (`UC-12`).
5. **Reciprocal regional consortium sharing (`UC-13`–`UC-16`):** Allow members to request titles not owned locally from partner libraries (`R11`), track arrival holds (`R12`) and returns (`R13`), and lend eligible campus copies to consortium partners via the ILL Hub API (`R14`).

---

## 2. Actors

The system interacts with three human primary roles (with `Student` and `Staff` specializing `Member`) and four external systems. Notably, **Partner library (via ILL Hub)** acts as a *supporting* actor when ITC borrows (`UC-13`–`UC-15`) and a *primary* actor when requesting an ITC copy (`UC-16`).

| ID | Actor | Kind | Role | Goals or Service Provided | Use Cases |
|----|-------|------|------|---------------------------|-----------|
| **A1** | **Member** (`Student`, `Staff`) | Person | Primary | Borrow/return copies, reserve books, pay fines, search catalogue, view account, request ILL; `Staff` also suggests purchases | `UC-01`–`UC-06`, `UC-12` (*Staff*), `UC-13` |
| **A2** | **Librarian** | Person | Primary | Maintain catalogue, extend loans, waive fines, receive and return shipped partner ILL items | `UC-07`–`UC-09`, `UC-14`, `UC-15` |
| **A3** | **Visitor (anonymous)** | Person | Primary | Search the public library catalogue without signing in | `UC-05` |
| **A4** | **University IdP** | System | Supporting | Authenticates university cards via OpenID Connect (`R10`) | `UC-11` (included by `UC-01`–`UC-04`, `UC-06`, `UC-12`, `UC-13`) |
| **A5** | **CampusPay** | System | Supporting | Processes online fine payments and returns transaction references (`R5`) | `UC-04` |
| **A6** | **Mail relay** | System | Supporting | Delivers due-date reminders, reservation/ILL arrival notices, and fine alerts (`R8`) | `UC-02`, `UC-10`, `UC-14`, `UC-15` |
| **A7** | **Partner library (via ILL Hub)** | System | Primary & Supporting | *Supporting:* fulfils ITC borrowing, intake, and return notices (`R11`–`R13`); *Primary:* requests available ITC copies (`R14`) | `UC-13`–`UC-15` (*supporting*), `UC-16` (*primary*) |

---

## 3. In-Scope Use Cases (`UC-01`–`UC-16`)

Priorities follow **MoSCoW** (**Must** = core campus launch; **Should** = service automation & consortium rollout; **Could** = optional enhancement gated on product-owner sign-off).

| ID | Package | Use Case | Primary Actor | One-Line Goal | Reqs | Priority |
|----|---------|----------|---------------|---------------|------|----------|
| `UC-01` | Circulation | Borrow book | Member | Check out an available copy with a university card when outstanding fines do not exceed `10.00`. | R1, R3, R4, R10 | **Must** |
| `UC-02` | Circulation | Return book | Member | Return a borrowed copy at a desk or kiosk so the loan closes immediately and holds/fines update. | R2, R3, R4, R6, R8, R10 | **Must** |
| `UC-03` | Circulation | Reserve book | Member | Join the reservation queue for an on-loan title to receive a 3-day hold upon return. | R3, R10 | **Should** |
| `UC-04` | Payments | Pay fine | Member | Settle outstanding local or ILL overdue fines online via CampusPay (`<<extend>>` on `UC-02`, `UC-15`). | R4, R5, R10, R13 | **Must** |
| `UC-05` | Catalogue | Search catalogue | Member, Visitor | Search titles and inspect real-time copy availability without authentication. | R9 | **Must** |
| `UC-06` | Circulation | View my account | Member | Inspect active loans, reservation queue positions, ILL requests, and unpaid fines. | R9, R10 | **Must** |
| `UC-07` | Catalogue | Manage catalogue | Librarian | Add titles and physical copies, edit bibliographic metadata, and withdraw damaged copies. | R6 | **Must** |
| `UC-08` | Circulation | Extend loan | Librarian | Extend an active loan's due date while recording an auditable reason. | R7 | **Should** |
| `UC-09` | Payments | Waive fine | Librarian | Cancel an unpaid fine in whole while recording an auditable reason. | R4, R7 | **Should** |
| `UC-10` | Notifications | Send due-date reminders | System (`<<time>>`) | Dispatch e-mail reminders via the Mail relay 2 days before open loans fall due. | R8 | **Should** |
| `UC-11` | Circulation | Authenticate | *(Included subfunction)* | Verify a Member's university card against the University IdP without storing passwords. | R1, R10 | **Must** |
| `UC-12` | Catalogue | Request purchase | Staff | Suggest a new title for acquisition (`<<extend>>` on `UC-13` when unavailable across consortium). | OQ-7, R11 | **Could** |
| `UC-13` | Inter-library loans | Request inter-library loan | Member | Request a title not owned locally from a consortium partner library through the ILL Hub API. | R4, R10, R11 | **Should** |
| `UC-14` | Inter-library loans | Receive partner item | Librarian | Log an arrived partner shipment, hold it 3 days for the requesting Member, and send pickup e-mail. | R3, R8, R12 | **Should** |
| `UC-15` | Inter-library loans | Return partner item | Librarian | Close a Member's ILL loan, assess any overdue fine (`UC-04`), and report return dispatch to ILL Hub. | R2, R4, R8, R13 | **Should** |
| `UC-16` | Inter-library loans | Lend copy to partner | Partner library | Allocate an available, unreserved campus copy to an inbound partner request over the ILL Hub API. | R3, R14 | **Should** |

---

## 4. Out of Scope

1. **University IdP credential and account administration:** Provisioning cards, resetting passwords, and OIDC user directories belong to central University IT (`UC-11` consumes tokens only; `R10`).
2. **Payment card vaulting, bank settlement, and refunds in CampusPay:** Card capture, PCI-DSS compliance, and chargeback disputes remain inside CampusPay (`UC-04` exchanges payment amounts and idempotent references only; `R5`).
3. **Vendor procurement, purchase orders, and acquisition accounting:** Buying books from publishers sits in university finance; librarians only register acquired copies (`UC-07`) and optionally review staff suggestions (`UC-12`).
4. **SMTP relay infrastructure and mailbox delivery:** Retry queues at the MTA layer, bounce handling, and student inbox hosting belong to the university Mail relay (`UC-02`, `UC-10`, `UC-14`, `UC-15` hand off formatted messages; `R8`).
5. **Physical shelving, kiosk hardware servicing, and campus card printing:** Physical library operations and terminal hardware maintenance sit outside software scope (`UC-01`, `UC-02`).
6. **Physical courier transport, customs, and transit insurance between consortium libraries:** Physical parcel carriage is governed by the consortium courier contract; the system tracks digital manifest states only (`UC-14`, `UC-15`, `UC-16`).
7. **Inter-university financial clearing and net-lender consortium billing:** Annual financial balancing between partner universities is administered externally by the consortium secretariat, not inside member fine payments (`UC-04`, `UC-13`–`UC-16`).

---

## 5. Assumptions and External Dependencies

- **University IdP (`UC-11`):** Exposes an OpenID Connect endpoint reachable from desk and kiosk backends with `< 1 s` median latency so kiosk checkouts (`UC-01`) finish within 3 seconds; unauthenticated barcode fallback (`UC-02 2a`) protects returns during IdP outages.
- **CampusPay API (`UC-04`):** Supports idempotent payment references so retries after timeouts (`UC-04 7a`) never double-charge a Member, and processes overdue fines identically for local (`UC-02`) and ILL (`UC-15`) loans.
- **University Mail Relay (`UC-02`, `UC-10`, `UC-14`, `UC-15`):** Accepts outbound notifications asynchronously; mail outages must never roll back loan closures (`UC-02`, `UC-15`) or parcel intake (`UC-14`).
- **Consortium ILL Hub API (`UC-13`–`UC-16`):** Provides REST/JSON endpoints for consortium availability lookup, idempotent borrowing requests (`UC-13`), shipment/receipt webhooks (`UC-14`, `UC-15`), and authenticated inbound partner lending requests (`UC-16`). When unreachable, outbound requests and return dispatches queue locally (`UC-13 5a`, `UC-15 5a`).
- **Circulation Policy Defaults:** Standard local loans assume a 28-day period (`OQ-1`) and an internal daily scheduler triggers `UC-10` reminders and 3-day hold expiries (`R3`, `UC-14 5a`).

---

## 6. Open Questions (with Owners)

| ID | Use Cases | Open Question | Owner | Working Assumption / Target |
|----|-----------|---------------|-------|-----------------------------|
| `OQ-7` | `UC-12`, `UC-13` | Confirm whether Staff-only `UC-12 Request purchase` (including its `<<extend>>` offer when `UC-13` finds no consortium copy) ships in Phase 1 or defers to Phase 2. | **Library Director** (Product Owner) | Modelled as **Could** priority; `RequestPurchaseTest` marked `@Disabled` until signed off. |
| `OQ-8` | `UC-01`–`UC-03`, `UC-10` | When a 3-day reservation hold (`R3`) expires uncollected, should the daily job auto-assign the copy to the next queued reserver or return it directly to `AVAILABLE`? | **Head of Circulation** | Advance to next reserver in queue and send `R8` notice; else mark `AVAILABLE`. |
| `OQ-12` | `UC-13` | What is the maximum number of concurrent active ILL requests per Member, and are any consortium shipping costs passed to the borrower? | **Library Director & Consortium Board** | Cap of 3 active ILL requests per Member; `0.00` borrower shipping fee. |
| `OQ-13` | `UC-14`, `UC-15` | Does the consortium agreement mandate a 5-day pickup window for shipped partner items (`UC-14`) rather than the 3-day local hold (`R3`)? | **Consortium ILL Working Group** | Reuses 3-day hold (`R3`) until consortium bylaws specify otherwise. |
| `OQ-14` | `UC-04`, `UC-15` | Do overdue partner items (`UC-15 4a`) accrue the local `0.50`/day fine (`R4`) or a higher consortium recall penalty rate? | **Library Director & Finance Office** | Uses standard `0.50`/day rate (`R4`) settled via CampusPay (`UC-04`). |
| `OQ-15` | `UC-07`, `UC-16` | Should single-copy titles and course-reserve textbooks be automatically excluded from outbound partner lending (`UC-16`)? | **Head Librarian (Cataloguing)** | Reference/course-reserve flag in `UC-07` blocks `UC-16` (`2a COPY_NOT_AVAILABLE`). |
