# Requirements-to-Use-Cases Traceability Matrix — Campus Library System

## 1. Requirements × Use Cases Matrix (`R1`–`R10` vs. `UC-01`–`UC-12`)

Cells mark `x` where a use case's main success scenario covers the requirement, or `x (<ext>)` where specific extension/step clauses in `specs/` enforce it.

| Req | Summary | UC-01 | UC-02 | UC-03 | UC-04 | UC-05 | UC-06 | UC-07 | UC-08 | UC-09 | UC-10 | UC-11 | UC-12 | Test class (JUnit 6) |
|-----|---------|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|----------------------|
| **R1** | Borrow available copy with university card (desk or kiosk) | `x` | | | | | | | | | | `x` | | `BorrowBookTest`, `AuthenticateTest` |
| **R2** | Return borrowed copy; close loan immediately | | `x` | | | | | | | | | | | `ReturnBookTest` |
| **R3** | Reserve on-loan book; hold 3 days on return for reserver | `x (4a, 4b)` | `x (6a)` | `x` | | | | | | | | | | `ReserveBookTest`, `BorrowBookTest`, `ReturnBookTest` |
| **R4** | Late return fine `0.50`/day; fine `> 10.00` blocks borrowing | `x (3, 3a)` | `x (5a)` | | `x` | | | | | `x` | | | | `BorrowBookTest`, `ReturnBookTest`, `PayFineTest`, `WaiveFineTest` |
| **R5** | Pay outstanding fines online through CampusPay | | | | `x` | | | | | | | | | `PayFineTest` |
| **R6** | Librarian manages catalogue (add/update, withdraw damaged) | | `x (3b)` | | | | | `x` | | | | | | `ManageCatalogueTest`, `ReturnBookTest` |
| **R7** | Librarian extends loan or waives fine with recorded reason | | | | | | | | `x` | `x` | | | | `ExtendLoanTest`, `WaiveFineTest` |
| **R8** | E-mail via Mail relay (2-day due reminder, reservation ready, fine issued) | | `x (5a, 6a)` | | | | | | | | `x` | | | `SendDueDateRemindersTest`, `ReturnBookTest` |
| **R9** | Anonymous catalogue search; member views loans, reservations, fines | | | | | `x` | `x` | | | | | | | `SearchCatalogueTest`, `ViewAccountTest` |
| **R10** | Verify member identity via University IdP; never store passwords | `x (2, 2a, 2b)` | `x (2, 2a)` | `x` | `x (2, 2a)` | | `x` | | | | | `x` | | `AuthenticateTest`, `BorrowBookTest`, `ReturnBookTest`, `ReserveBookTest`, `PayFineTest`, `ViewAccountTest` |

---

## 2. Planned JUnit 6 Test Classes (One per Use Case) & Scenario Methods

### Use Case → JUnit 6 Test Class Mapping

| Use Case | Planned JUnit 6 Test Class | Test Seam / Collaborator Doubles |
|----------|----------------------------|----------------------------------|
| `UC-01` Borrow book | `BorrowBookTest` | `IdentityProviderPort` stub, `LoanRepository`, `CatalogueRepository`, `FineQuery` |
| `UC-02` Return book | `ReturnBookTest` | `IdentityProviderPort` stub, `MailRelayPort` spy, `Clock.fixed(...)` |
| `UC-03` Reserve book | `ReserveBookTest` | `IdentityProviderPort` stub, `ReservationQueueRepository` |
| `UC-04` Pay fine | `PayFineTest` | `IdentityProviderPort` stub, `CampusPayPort` mock/fake (idempotency reference check) |
| `UC-05` Search catalogue | `SearchCatalogueTest` | Anonymous context (no IdP token required), `CatalogueRepository` fixture |
| `UC-06` View my account | `ViewAccountTest` | `IdentityProviderPort` stub, read-model projection of loans, reservations, fines |
| `UC-07` Manage catalogue | `ManageCatalogueTest` | Librarian session, `CatalogueRepository` (add title/copy, update metadata, withdraw copy) |
| `UC-08` Extend loan | `ExtendLoanTest` | Librarian session, non-blank reason validation (`R7`), updated due date |
| `UC-09` Waive fine | `WaiveFineTest` | Librarian session, non-blank reason validation (`R7`), cleared fine balance (`R4`) |
| `UC-10` Send due-date reminders | `SendDueDateRemindersTest` | Injected `java.time.Clock` (`dueDate.minusDays(2)`), `MailRelayPort` spy |
| `UC-11` Authenticate | `AuthenticateTest` | `IdentityProviderPort` OIDC token stub/mock; assertion that no password column/hash exists (`R10`) |
| `UC-12` Request purchase | `RequestPurchaseTest` | Staff role assertion (`Student` rejected with `FORBIDDEN`); `@Disabled("Pending OQ-7")` until PO confirms `R11` |

### Scenario Test Methods for the Three Specified Use Cases (`UC-01`, `UC-02`, `UC-04`)

- **`BorrowBookTest` (`specs/UC-01-borrow-book.md` & `specs/UC-01-borrow-book.feature`):**
  - `mainSuccessScenario` — authenticated member with `10.00` fine (`<= 10.00` cap) borrows `AVAILABLE` copy; loan created with 28-day due date and copy marked `ON_LOAN`
  - `ext2aCardRejected` — IdP rejects card (`CARD_REJECTED`); no loan created, copy stays `AVAILABLE`
  - `ext2bIdpUnavailable` — IdP times out (`IDP_UNAVAILABLE`); no loan created, copy stays `AVAILABLE`
  - `ext3aFineAboveLimit` — outstanding fine `12.50 > 10.00` (`FINE_LIMIT`); member told `12.50` owed, offered `UC-04 Pay fine`, copy stays `AVAILABLE`
  - `ext4aCopyReservedForAnotherMember` — copy held for another member (`RESERVED`); loan refused, hold preserved
  - `ext4bCopyReservedForSameMember` — copy held for this member; reservation marked fulfilled, loan created, copy marked `ON_LOAN`
  - `ext4cCopyNotAvailable` — copy already `ON_LOAN` or withdrawn (`NOT_AVAILABLE`); loan refused

- **`ReturnBookTest` (`specs/UC-02-return-book.md`):**
  - `mainSuccessScenario` — on-time return closes loan immediately with today's return date, issues no fine, and marks copy `AVAILABLE`
  - `ext2aIdpUnavailableClosesLoanByCopyOnly` — IdP rejects card or fails to respond; system resolves open loan from copy barcode alone and closes it immediately so fines stop accruing (`R2`, `R4`)
  - `ext3aCopyHasNoOpenLoan` — copy is not borrowed or barcode is unknown; copy logged for Librarian inspection and use case fails safely
  - `ext3bDamagedCopyFlaggedNotAvailable` — member reports damaged copy; loan is closed, damage flagged for Librarian (`UC-07`, `R6`), and copy is not made `AVAILABLE`
  - `ext5aLateReturnIssuesFineEmailsAndOffersPayment` — overdue return issues `0.50`/day fine, queues *"fine issued"* e-mail via Mail relay (`R8`), and triggers extension point `fine outstanding` (`UC-04 Pay fine`)
  - `ext6aWaitingReservationHoldsCopyAndNotifiesMember` — returned title has waiting reservation; copy held 3 days for first queued member (`R3`) and *"reservation ready"* e-mail sent via Mail relay (`R8`)

- **`PayFineTest` (`specs/UC-04-pay-fine.md`):**
  - `mainSuccessScenario` — authenticated member selects fines and pays via CampusPay; confirmation marks fines paid with CampusPay transaction reference and unblocks borrowing when balance `<= 10.00`
  - `ext2aAuthenticationFailed` — IdP rejects card or does not answer (`CARD_REJECTED` / `IDP_UNAVAILABLE`); no fine changes
  - `ext3aNoOutstandingFines` — fines already paid or waived (`UC-09`); member told nothing is owed
  - `ext5aCampusPayUnreachable` — CampusPay unavailable; member asked to retry later, nothing charged, no fine modified
  - `ext6aCampusPayDeclinesPayment` — payment declined; attempt recorded and retry offered reusing the same payment reference
  - `ext7aConfirmationTimeoutMarksPendingAndPollsIdempotently` — CampusPay confirmation times out; payment marked `PENDING` (fine not marked paid) and status polled with the same idempotent reference until resolved

---

## 3. Traceability Findings & Resolutions

*(Open question IDs continue sequentially from `OQ-1`–`OQ-6` recorded in `specs/UC-01`, `UC-02`, and `UC-04`.)*

### Forward Analysis (`R -> UC`: requirements or clauses without clear use case coverage)

1. **`R8` reservation-ready notice was mis-wired to `UC-03` in `library-v2` (Diagram Fix Applied):**
   - *Finding:* Every `R8` notification now traces cleanly to `UC-10` (2-day due-date reminder) and `UC-02` (`5a` fine-issued e-mail, `6a` reservation-ready e-mail). Reading row `R8` reveals that `UC-03 Reserve book` does **not** send any `R8` e-mail (placing a hold happens while the book is still out on loan; the *"reservation ready"* e-mail fires only when the copy is returned in `UC-02` step `6a.2`). In `library-v2.puml`, `UC-03 --- MailRelay` was an obsolete leftover from `library-v1`.
   - *Resolution:* **Removed `UC03 --- MailRelay` in `diagrams/library-final.puml`**, leaving `Mail relay` connected solely to `UC-02` and `UC-10`.

2. **`R3` 3-day reservation hold expiry has no explicit release step (`OQ-8`):**
   - *Finding:* `UC-03` creates a reservation, `UC-02 (6a)` starts the 3-day hold window, and `UC-01 (4a, 4b)` enforces pickup, but no step defines what happens after 3 days if the reserving member never picks up the copy.
   - *Resolution:* **Documented on the `<<time>>` scheduler note in `diagrams/library-final.puml` and recorded `OQ-8`** for the Library Director: *When a 3-day reservation hold expires uncollected, should the daily scheduled job automatically assign the copy to the next waiting member in the queue (sending a new `R8` reservation-ready e-mail) or return it straight to `AVAILABLE`?*

3. **`R4` accruing fine on unreturned overdue loans vs. fine at return time (`OQ-9`):**
   - *Finding:* `UC-02 (5a)` calculates the `0.50`/day fine upon return, whereas `UC-01 (3a)` blocks new loans when outstanding fines exceed `10.00`. If a member keeps a book 25 days overdue without returning it yet (`12.50` accrued), `R4` does not state whether unreturned overdue loans already count toward the `10.00` borrowing block.
   - *Resolution:* **Recorded `OQ-9`** for the Library Director: *Does the `10.00` borrowing cap include accrued `0.50`/day charges on currently overdue open loans, or only billed fines from completed late returns?*

4. **`R10` Librarian sign-in mechanism (`OQ-10`):**
   - *Finding:* `R10` specifies University IdP authentication for *members* (`UC-01`–`UC-04`, `UC-06`), leaving librarian authentication for `UC-07`–`UC-09` unspecified.
   - *Resolution:* **Recorded `OQ-10`** for the Library Director: *Do librarians also authenticate through the University IdP (`UC-11`), or via a dedicated staff/admin directory?* Kept `UC-07`–`UC-09` free of `<<include>> UC-11` arrows in `library-final.puml` to avoid unverified clutter.

### Backward Analysis (`UC -> R`: use cases with no requirement — gold plating check)

1. **`UC-12 Request purchase` (and the `Student` / `Staff` actor split) has zero `x` entries in `R1`–`R10` (`OQ-7`):**
   - *Finding:* Column `UC-12` is completely blank across `R1`–`R10`. It comes from a side remark in the director interview (*"staff may suggest titles to buy"*), whereas `actors.md` explicitly listed book purchasing/acquisition as out of scope for `R1`–`R10`. Without `UC-12`, `Student` and `Staff` have identical permissions and collapse into `Member`.
   - *Resolution:* **Recorded `OQ-7`** for the Product Owner (Library Director): *Should `UC-12 Request purchase` (Staff only) be promoted to formal requirement `R11` for v1, or removed as gold plating and deferred to v2 (collapsing `Student`/`Staff` back into `Member`)?* Retained provisionally in `diagrams/library-final.puml` (keeping 12 use cases within the 8–12 limit and preserving the `Student`/`Staff --|> Member` generalization) with `RequestPurchaseTest` marked `@Disabled("Pending OQ-7")` until signed off.

2. **`UC-02 Return book` unconditionally includes `UC-11 Authenticate`, though `2a` permits unauthenticated fallback (`OQ-11`):**
   - *Finding:* `UC02 ..> UC11 : <<include>>` models step 2 of `UC-02` (kiosk/desk asks for the card), while extension `2a` closes the loan by copy barcode alone if the IdP fails so `R2` is never blocked.
   - *Resolution:* **Kept `UC02 ..> UC11 : <<include>>`** to match step 2 of `specs/UC-02-return-book.md` and **recorded `OQ-11`**: *Should book-drop returns allow scanning the copy barcode directly without prompting for a university card at all (making authentication optional rather than included in `UC-02`)?*

### Use Case → Test Analysis (`UC -> Test`: testability gaps & resolutions)

1. **Testing time-triggered `UC-10 Send due-date reminders` without sleeping:**
   - *Finding:* `UC-10` has no human primary actor and triggers 2 days before a loan's due date.
   - *Resolution:* Inject `java.time.Clock` into the reminder service; `SendDueDateRemindersTest` passes `Clock.fixed(...)` set to `dueDate.minusDays(2)` and verifies outgoing messages on a `MailRelayPort` spy.

2. **Testing external supporting actors (`University IdP`, `CampusPay`, `Mail relay`) offline and deterministically:**
   - *Finding:* `UC-11` (`IdP`), `UC-04` (`CampusPay`), and `UC-02`/`UC-10` (`Mail relay`) talk to external systems that may reject requests or time out (`UC-01` `2a`/`2b`, `UC-02` `Special requirements`, `UC-04` `5a`/`6a`/`7a`).
   - *Resolution:* Wrap all three external actors behind ports (`IdentityProviderPort`, `CampusPayPort`, `MailRelayPort`) and inject deterministic stubs/fakes in JUnit 6, including a failing `MailRelayPort` test in `ReturnBookTest` proving step 4 still closes the loan when e-mail delivery is down.

---

## 4. Consolidated Open Questions Register (`OQ-1`–`OQ-11`)

| ID | Source | Question for Product Owner (Library Director) | Current Assumption / Status |
|----|--------|-----------------------------------------------|-----------------------------|
| `OQ-1` | `UC-01` spec | What is the standard loan period, and does it differ between Students and Staff? | Assumed 28 days for all members |
| `OQ-2` | `UC-01` spec | Is there a maximum number of concurrent open loans per member? | Assumed no cap until specified |
| `OQ-3` | `UC-02` spec | How are overdue days rounded (`returnDate - dueDate`)? | Returning on the due date costs `0.00` |
| `OQ-4` | `UC-02` spec | Does returning a damaged copy incur a replacement/damage fee? | Only flagged for Librarian withdrawal (`R6`) |
| `OQ-5` | `UC-04` spec | Can fines be paid in cash at the library desk (recorded by a Librarian)? | Online via CampusPay only (`R5`) |
| `OQ-6` | `UC-04` spec | Are partial payments of a single fine permitted? | Whole fines only |
| `OQ-7` | Matrix (`UC-12`) | Promote Staff-only `UC-12 Request purchase` to formal requirement `R11`, or drop as gold plating? | Provisionally shown in `library-final`; test gated |
| `OQ-8` | Matrix (`R3`) | When a 3-day reservation hold expires, auto-advance to next reserver or mark `AVAILABLE`? | Handled in daily scheduled job alongside `UC-10` |
| `OQ-9` | Matrix (`R4`) | Do unreturned overdue loans accrue daily toward the `10.00` checkout block before return? | Checked against recorded outstanding fines |
| `OQ-10` | Matrix (`R10`) | Do Librarians sign in via the University IdP (`UC-11`) or a separate admin directory? | `UC-07`–`UC-09` omit `<<include>> UC-11` for now |
| `OQ-11` | Matrix (`UC-02`) | Allow anonymous book-drop returns by copy barcode without prompting for a card first? | Card prompted (`UC-11`), barcode fallback on failure (`2a`) |
