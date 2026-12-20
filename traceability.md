# Requirements-to-Use-Cases Traceability Matrix — Campus Library System

## 1. Requirements × Use Cases Matrix (`R1`–`R14` vs. `UC-01`–`UC-16`)

Cells mark `x` where a use case's main success scenario covers the requirement, or `x (<ext>)` where specific extension/step clauses in `specs/` enforce it. Requirements `R11`–`R14` and use cases `UC-13`–`UC-16` extend the core system for the regional Inter-Library Loan (ILL) consortium (`diagrams/ill.puml`, `diagrams/packages.puml`, `docs/scope.md`).

| Req | Summary | UC-01 | UC-02 | UC-03 | UC-04 | UC-05 | UC-06 | UC-07 | UC-08 | UC-09 | UC-10 | UC-11 | UC-12 | UC-13 | UC-14 | UC-15 | UC-16 | Test class (JUnit 6) |
|-----|---------|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|:-----:|----------------------|
| **R1** | Borrow available copy with university card (desk or kiosk) | `x` | | | | | | | | | | `x` | | | | | | `BorrowBookTest`, `AuthenticateTest` |
| **R2** | Return borrowed copy; close loan immediately | | `x` | | | | | | | | | | | | | `x (2)` | | `ReturnBookTest`, `ReturnPartnerItemTest` |
| **R3** | Reserve on-loan book; hold 3 days on return for reserver | `x (4a, 4b)` | `x (6a)` | `x` | | | | | | | | | | | `x (5, 5a)` | | `x (2, 2a)` | `ReserveBookTest`, `BorrowBookTest`, `ReturnBookTest`, `ReceivePartnerItemTest`, `LendCopyToPartnerTest` |
| **R4** | Late return fine `0.50`/day; fine `> 10.00` blocks borrowing | `x (3, 3a)` | `x (5a)` | | `x` | | | | | `x` | | | | `x (2)` | | `x (4a)` | | `BorrowBookTest`, `ReturnBookTest`, `PayFineTest`, `WaiveFineTest`, `RequestInterLibraryLoanTest`, `ReturnPartnerItemTest` |
| **R5** | Pay outstanding fines online through CampusPay | | | | `x` | | | | | | | | | | | | | `PayFineTest` |
| **R6** | Librarian manages catalogue (add/update, withdraw damaged) | | `x (3b)` | | | | | `x` | | | | | | | | | | `ManageCatalogueTest`, `ReturnBookTest` |
| **R7** | Librarian extends loan or waives fine with recorded reason | | | | | | | | `x` | `x` | | | | | | | | `ExtendLoanTest`, `WaiveFineTest` |
| **R8** | E-mail via Mail relay (2-day due reminder, reservation/ILL ready, fine issued) | | `x (5a, 6a)` | | | | | | | | `x` | | | | `x (6)` | `x (4a)` | | `SendDueDateRemindersTest`, `ReturnBookTest`, `ReceivePartnerItemTest`, `ReturnPartnerItemTest` |
| **R9** | Anonymous catalogue search; member views loans, reservations, fines | | | | | `x` | `x` | | | | | | | | | | | `SearchCatalogueTest`, `ViewAccountTest` |
| **R10** | Verify member identity via University IdP; never store passwords | `x (2, 2a, 2b)` | `x (2, 2a)` | `x` | `x (2, 2a)` | | `x` | | | | | `x` | `x` | `x (2)` | | | | `AuthenticateTest`, `BorrowBookTest`, `ReturnBookTest`, `ReserveBookTest`, `PayFineTest`, `ViewAccountTest`, `RequestInterLibraryLoanTest` |
| **R11** | Member requests title not owned locally from partner library via ILL Hub API | | | | | | | | | | | `x` | `x (ext)` | `x` | | | | `RequestInterLibraryLoanTest`, `RequestPurchaseTest` |
| **R12** | Librarian receives shipped partner item, holds for member, sends arrival e-mail | | | | | | | | | | | | | | `x` | | | `ReceivePartnerItemTest` |
| **R13** | Librarian closes member ILL loan, assesses overdue fine, dispatches partner return | | | | `x (ext)` | | | | | | | | | | | `x` | | `ReturnPartnerItemTest`, `PayFineTest` |
| **R14** | Partner library requests campus copy via ILL Hub API; lend available unreserved copy | | | | | | | | | | | | | | | | `x` | `LendCopyToPartnerTest` |

---

## 2. JUnit 6 Test Plan Classes (`src/test/java/edu/itc/library/usecases/`) & Scenario Methods

Run any single use case test suite via JUnit 6 `@Tag("UC-nn")`:

```bash
./mvnw test -Dgroups=UC-01
./mvnw -q test -Dgroups=UC-13
```

### Use Case → JUnit 6 Test Class & Package Mapping

| Use Case | Package | JUnit 6 Test Class (`@Tag`) | Test Seam / Collaborator Doubles |
|----------|---------|-----------------------------|----------------------------------|
| `UC-01` Borrow book | Circulation | `BorrowBookTest` (`UC-01`) | `IdentityProviderPort` stub, `LoanRepository`, `CatalogueRepository`, `FineQuery` |
| `UC-02` Return book | Circulation | `ReturnBookTest` (`UC-02`) | `IdentityProviderPort` stub, `MailRelayPort` spy, `Clock.fixed(...)` |
| `UC-03` Reserve book | Circulation | `ReserveBookTest` (`UC-03`) | `IdentityProviderPort` stub, `ReservationQueueRepository` |
| `UC-04` Pay fine | Payments | `PayFineTest` (`UC-04`) | `IdentityProviderPort` stub, `CampusPayPort` mock/fake (idempotency reference check) |
| `UC-05` Search catalogue | Catalogue | `SearchCatalogueTest` (`UC-05`) | Anonymous context (no IdP token required), `CatalogueRepository` fixture |
| `UC-06` View my account | Circulation | `ViewAccountTest` (`UC-06`) | `IdentityProviderPort` stub, read-model projection of loans, reservations, ILL requests, fines |
| `UC-07` Manage catalogue | Catalogue | `ManageCatalogueTest` (`UC-07`) | Librarian session, `CatalogueRepository` (add title/copy, update metadata, withdraw copy) |
| `UC-08` Extend loan | Circulation | `ExtendLoanTest` (`UC-08`) | Librarian session, non-blank reason validation (`R7`), updated due date |
| `UC-09` Waive fine | Payments | `WaiveFineTest` (`UC-09`) | Librarian session, non-blank reason validation (`R7`), cleared fine balance (`R4`) |
| `UC-10` Send due-date reminders | Notifications | `SendDueDateRemindersTest` (`UC-10`) | Injected `java.time.Clock` (`dueDate.minusDays(2)`), `MailRelayPort` spy |
| `UC-11` Authenticate | Circulation | `AuthenticateTest` (`UC-11`) | `IdentityProviderPort` OIDC token stub/mock; assertion that no password column/hash exists (`R10`) |
| `UC-12` Request purchase | Catalogue | `RequestPurchaseTest` (`UC-12`) | Staff role assertion (`Student` rejected with `FORBIDDEN`); `@Disabled("Pending OQ-7")` until PO confirms |
| `UC-13` Request inter-library loan | Inter-library loans | `RequestInterLibraryLoanTest` (`UC-13`) | `IdentityProviderPort` stub, `IllHubClientPort` mock/fake (idempotent request key, retry queue) |
| `UC-14` Receive partner item | Inter-library loans | `ReceivePartnerItemTest` (`UC-14`) | Librarian session, `IllHubClientPort` mock, `MailRelayPort` spy, `Clock.fixed(...)` for hold expiry |
| `UC-15` Return partner item | Inter-library loans | `ReturnPartnerItemTest` (`UC-15`) | Librarian session, `IllHubClientPort` mock, `MailRelayPort` spy, `FineLedger` (`0.50`/day overdue) |
| `UC-16` Lend copy to partner | Inter-library loans | `LendCopyToPartnerTest` (`UC-16`) | Inbound `IllHubWebhookController` / `IllLendingService`, `CatalogueRepository`, `ReservationQueueRepository` |

### Scenario Test Methods for Specified Core Use Cases (`UC-01`, `UC-02`, `UC-04`)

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

### Scenario Test Methods for Specified ILL Subsystem Use Cases (`UC-13`–`UC-16`)

- **`RequestInterLibraryLoanTest` (`specs/UC-13-request-ill.md`):**
  - `mainSuccessScenario` — authenticated member within fine cap forwards request to partner library via ILL Hub (`REQUESTED`)
  - `ext3aTitleNotAvailable` — no partner holds lendable copy (`TITLE_NOT_IN_CONSORTIUM`); offers `UC-12 Request purchase` if actor is Staff
  - `ext5aHubUnreachable` — ILL Hub times out; request persisted as `QUEUED_FOR_RETRY` with idempotent key

- **`ReceivePartnerItemTest` (`specs/UC-14-receive-partner-item.md`):**
  - `mainSuccessScenario` — receipt acknowledged to ILL Hub, copy held 3 days (`HELD_FOR_PICKUP`), arrival e-mail dispatched via Mail relay
  - `ext2aUnknownIllRequestReference` — parcel matches no open ILL request (`UNKNOWN_ILL_REFERENCE`)
  - `ext3aDamagedInTransit` — transit damage reported to ILL Hub and copy marked `QUARANTINED_FOR_RETURN` without charging Member
  - `ext5aHoldExpiredUncollected` — 3-day pickup hold expires uncollected; marked `EXPIRED` and queued for `UC-15` return

- **`ReturnPartnerItemTest` (`specs/UC-15-return-partner-item.md`):**
  - `mainSuccessScenario` — Member's ILL loan closed immediately and return dispatch reported to Partner library via ILL Hub
  - `ext4aPartnerItemOverdue` — late return issues `0.50`/day fine, dispatches *"fine issued"* e-mail via Mail relay, and triggers `UC-04 Pay fine` extension
  - `ext5aHubUnreachableQueuesReturnNotice` — Member loan stays closed locally while return dispatch notice queues for background retry

- **`LendCopyToPartnerTest` (`specs/UC-16-lend-copy-to-partner.md`):**
  - `mainSuccessScenario` — inbound Partner library request allocates available, unreserved copy (`ON_ILL_LOAN`) and queues Librarian pull slip
  - `ext2aCopyNotAvailableOrReservedLocally` — all copies on loan, reserved locally (`R3`), or reference-only; declined with `COPY_NOT_AVAILABLE`
  - `ext4aPartnerOverdueAlert` — partner library retains copy past due date; automated overdue recall notice sent via ILL Hub

---

## 3. Challenge ILL & Package Dependency Justification

| Element | Relationship | Justification |
|---------|--------------|---------------|
| `ill.puml` actor | `Partner library (via ILL Hub)` drawn once on right | Follows UML role principle: acts as **supporting** actor in `UC-13`–`UC-15` (ITC initiates) and **primary** actor in `UC-16` (`Trigger` in `specs/UC-16-lend-copy-to-partner.md` starts from inbound ILL Hub request). |
| `ill.puml` include | `UC-13 ..> UC-11 : <<include>>` | Reuses `UC-11 Authenticate` so consortium borrowing enforces `R10` (University IdP card verification, zero stored passwords). |
| `ill.puml` extend #1 | `UC-12 .> UC-13 : <<extend>>` `[title not available in consortium]` | Optional recovery at extension point `title not available (step 3)`: when no consortium partner owns a lendable copy, eligible Staff may submit an acquisition suggestion (`UC-12`) without coupling normal ILL requests to cataloguing. |
| `ill.puml` extend #2 | `UC-04 .> UC-15 : <<extend>>` `[partner item overdue]` | Optional settlement at extension point `partner item overdue (step 4)`: on-time partner returns finish without payment, whereas overdue returns accrue `R4` fines and offer `UC-04 Pay fine` via CampusPay. |
| `packages.puml` DAG | `Payments`, `Catalogue` → `Inter-library loans` → `Circulation` → `Notifications` | Groups all 16 use cases into 5 cohesive packages with 7 `<<use>>` dependencies and **zero cycles** (strict topological rank `1 < 2 < 3 < 4 < 5`). Five edges trace directly to `<<include>>`/`<<extend>>` arrows (`Payments -> Circulation`: `UC-04 -> UC-11, UC-02`; `Payments -> ILL`: `UC-04 -> UC-15`; `Catalogue -> Circulation`: `UC-12 -> UC-11`; `Catalogue -> ILL`: `UC-12 -> UC-13`; `ILL -> Circulation`: `UC-13 -> UC-11`); the two edges to `Notifications` (`Circulation -> Notifications`, `ILL -> Notifications`) represent shared outbound `R8` e-mail notification dispatch via `Mail relay` (`UC-02`, `UC-14`, `UC-15`), not literal `<<include>>`/`<<extend>>` calls to `UC-10`. |

---

## 4. Traceability Findings & Resolutions

*(Open question IDs continue sequentially from `OQ-1`–`OQ-6` recorded in `specs/UC-01`, `UC-02`, and `UC-04`, and `OQ-12`–`OQ-15` recorded in `specs/UC-13`–`UC-16` and `docs/scope.md`.)*

### Forward Analysis (`R -> UC`: requirements or clauses without clear use case coverage)

1. **`R8` reservation-ready notice was mis-wired to `UC-03` in `library-v2` (Diagram Fix Applied):**
   - *Finding:* Every `R8` notification traces cleanly to `UC-10` (2-day due-date reminder), `UC-02` (`5a` fine-issued e-mail, `6a` reservation-ready e-mail), `UC-14` (ILL item arrival e-mail), and `UC-15` (`4a` ILL overdue fine e-mail). `UC-03 Reserve book` does **not** send any `R8` e-mail.
   - *Resolution:* **Removed `UC03 --- MailRelay` in `diagrams/library-final.puml`**, leaving `Mail relay` connected only to use cases that actually transmit notifications.

2. **`R3` 3-day reservation hold expiry has no explicit release step (`OQ-8`):**
   - *Finding:* `UC-03` creates a reservation, `UC-02 (6a)` starts the 3-day hold window, and `UC-01 (4a, 4b)` enforces pickup, while `UC-14 (5a)` expires uncollected ILL holds after 3 days (`OQ-13`).
   - *Resolution:* **Documented on the `<<time>>` scheduler note in `diagrams/library-final.puml` and recorded `OQ-8`**.

3. **`R4` accruing fine on unreturned overdue loans vs. fine at return time (`OQ-9`):**
   - *Finding:* `UC-02 (5a)` and `UC-15 (4a)` calculate `0.50`/day fines upon return, whereas `UC-01 (3a)` and `UC-13 (2)` block new loans when outstanding fines exceed `10.00`.
   - *Resolution:* **Recorded `OQ-9`** for the Library Director.

4. **`R10` Librarian sign-in mechanism (`OQ-10`):**
   - *Finding:* `R10` specifies University IdP authentication for *members* (`UC-01`–`UC-04`, `UC-06`, `UC-12`, `UC-13`), leaving librarian authentication for `UC-07`–`UC-09`, `UC-14`, `UC-15` unspecified.
   - *Resolution:* **Recorded `OQ-10`** for the Library Director.

### Backward Analysis (`UC -> R`: use cases with no requirement — gold plating check)

1. **`UC-12 Request purchase` has zero `x` entries in core `R1`–`R10` (`OQ-7`), and serves as an optional `<<extend>>` recovery for `R11` (`UC-13 3a`):**
   - *Finding:* `UC-12` originated from a director interview remark (*"staff may suggest titles to buy"*). In the consortium ILL subsystem, it also provides the natural optional extension when a requested title is unavailable across all partner libraries (`UC-13 3a`).
   - *Resolution:* **Assigned `Could` priority in `docs/scope.md` and recorded `OQ-7`** for the Library Director, keeping `RequestPurchaseTest` annotated with `@Disabled("Pending OQ-7")` until formally approved.

2. **`UC-02 Return book` unconditionally includes `UC-11 Authenticate`, though `2a` permits unauthenticated fallback (`OQ-11`):**
   - *Finding:* `UC02 ..> UC11 : <<include>>` models step 2 of `UC-02`, while extension `2a` closes the loan by copy barcode alone if the IdP fails so `R2` is never blocked.
   - *Resolution:* **Kept `UC02 ..> UC11 : <<include>>`** to match step 2 of `specs/UC-02-return-book.md` and **recorded `OQ-11`**.

### Use Case → Test Analysis (`UC -> Test`: testability gaps & resolutions)

1. **Testing time-triggered `UC-10` and hold expiries (`UC-14 5a`) without sleeping:**
   - *Resolution:* Inject `java.time.Clock` and use `Clock.fixed(...)` in `SendDueDateRemindersTest` and `ReceivePartnerItemTest`.

2. **Testing external actors (`University IdP`, `CampusPay`, `Mail relay`, `Partner library / ILL Hub`) deterministically offline:**
   - *Resolution:* Wrap all four external collaborators behind ports (`IdentityProviderPort`, `CampusPayPort`, `MailRelayPort`, `IllHubClientPort`) and inject Mockito 5 stubs/spies in the JUnit 6 suite.

---

## 5. Consolidated Open Questions Register (`OQ-1`–`OQ-15`)

| ID | Source | Owner | Question | Current Assumption / Status |
|----|--------|-------|----------|-----------------------------|
| `OQ-1` | `UC-01` spec | Library Director | What is the standard loan period, and does it differ between Students and Staff? | Assumed 28 days for all members |
| `OQ-2` | `UC-01` spec | Library Director | Is there a maximum number of concurrent open loans per member? | Assumed no cap until specified |
| `OQ-3` | `UC-02` spec | Head of Circulation | How are overdue days rounded (`returnDate - dueDate`)? | Returning on the due date costs `0.00` |
| `OQ-4` | `UC-02` spec | Library Director | Does returning a damaged copy incur a replacement/damage fee? | Only flagged for Librarian withdrawal (`R6`) |
| `OQ-5` | `UC-04` spec | Finance Office | Can fines be paid in cash at the library desk (recorded by a Librarian)? | Online via CampusPay only (`R5`) |
| `OQ-6` | `UC-04` spec | Finance Office | Are partial payments of a single fine permitted? | Whole fines only |
| `OQ-7` | Matrix (`UC-12`) | Library Director | Ship Staff-only `UC-12 Request purchase` (and its `UC-13 3a` extension) in Phase 1 or defer? | **Could** priority; `RequestPurchaseTest` `@Disabled` |
| `OQ-8` | Matrix (`R3`) | Head of Circulation | When a 3-day reservation hold expires, auto-advance to next reserver or mark `AVAILABLE`? | Advance to next reserver; else `AVAILABLE` |
| `OQ-9` | Matrix (`R4`) | Library Director | Do unreturned overdue loans accrue daily toward the `10.00` checkout block before return? | Checked against recorded outstanding fines |
| `OQ-10` | Matrix (`R10`) | University IT | Do Librarians sign in via the University IdP (`UC-11`) or a separate admin directory? | Librarian use cases omit `<<include>> UC-11` for now |
| `OQ-11` | Matrix (`UC-02`) | Head of Circulation | Allow anonymous book-drop returns by copy barcode without prompting for a card first? | Card prompted (`UC-11`), barcode fallback (`2a`) |
| `OQ-12` | `UC-13` spec | Library Director & Consortium Board | Is there a cap on concurrent ILL requests per Member, and any shipping charge? | Max 3 active ILL requests; `0.00` fee |
| `OQ-13` | `UC-14` spec | Consortium ILL Working Group | Should arrived partner items be held for 5 days instead of the local 3-day hold (`R3`)? | Reuses 3-day hold (`R3`) until amended |
| `OQ-14` | `UC-15` spec | Library Director & Finance Office | Do overdue partner items accrue the campus `0.50`/day rate (`R4`) or a consortium rate? | Uses `0.50`/day rate settled via `UC-04` |
| `OQ-15` | `UC-16` spec | Head Librarian (Cataloguing) | Exclude single-copy titles and course-reserve textbooks from outbound partner lending? | Excluded via reference-only flag (`2a`) |
