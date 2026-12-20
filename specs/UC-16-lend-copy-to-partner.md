# UC-16 Lend copy to partner

```text
USE CASE UC-16  Lend copy to partner
Scope         : Campus Library System (Inter-library loans package)
Level         : User goal
Primary actor : Partner library (via ILL Hub)
Supporting    : (Internal catalogue and loan ledger; Librarian fulfils physical
                pull-slip dispatch)
Goal          : An external consortium Partner library requests and obtains an
                available campus copy for outbound inter-library loan (R14).

Stakeholders and interests
  Partner library     - wants an immediate automated availability decision and
                        a committed due date over the ILL Hub API.
  Member (local)      - wants high-demand or locally reserved copies protected
                        from being shipped off campus (R3).
  Librarian           - wants clear pull slips for allocated copies and automatic
                        overdue recall alerts if a partner keeps a copy too long.
  Library director    - (offstage) wants reciprocal lending tracked separately
                        from local student/staff loans.

Preconditions : The Partner library is an authenticated consortium member on the
                ILL Hub API.
Minimal guar. : Locally loaned, reserved (R3), withdrawn, or reference-only
                copies are never allocated to a partner library.
Success guar. : One available copy is marked ON_ILL_LOAN linked to the borrowing
                Partner library and due date, a dispatch pull task is queued for
                campus staff, and the ILL Hub receives approval confirmation.
Trigger       : The Partner library sends an inbound lending request to the
                Campus Library System through the consortium ILL Hub API.

Main success scenario
  1. Partner library (via ILL Hub) submits a lending request specifying ISBN/title,
     borrowing institution ID, and requested loan window.
  2. System checks the catalogue and verifies that an AVAILABLE copy exists with
     no active local reservations (R3) and is eligible for consortium lending.
  3. System allocates the copy, creates an outbound ILL loan record with the
     consortium loan due date, and marks the copy ON_ILL_LOAN.
  4. System queues a dispatch pull slip for a campus Librarian to pack and ship
     the copy, and confirms approval and due date to the Partner library via the
     ILL Hub API.
  5. When the copy returns from the Partner library and is scanned in, System
     closes the outbound ILL loan and restores the copy to AVAILABLE (or holds
     it for any local reservation placed while away, R3).

Extensions
  2a. All campus copies are ON_LOAN, held for a local reservation (R3),
      withdrawn, or marked local-reference-only:
      1. System declines the inbound request via the ILL Hub API with reason
         COPY_NOT_AVAILABLE.
      2. No copy status changes.
      Use case fails.
  4a. The Partner library fails to return the copy by the consortium due date:
      1. System sends an automated overdue recall notification to the Partner
         library via the ILL Hub API and flags the outbound loan for Librarian
         follow-up.
      Use case continues awaiting return at step 5.

Special requirements
  - Inbound ILL Hub availability checks and copy allocation execute atomically so
    a simultaneous local kiosk checkout (UC-01) and partner request (UC-16)
    cannot double-book the same physical copy.

Business rules
  R3  Local member reservations take priority over outbound partner lending.
  R14 The campus library lends available, unreserved copies to consortium
      partner libraries via the ILL Hub API.

Open issues
  OQ-15 Should textbooks on high-demand course reserve or single-copy titles be
        automatically excluded from outbound partner lending (UC-16)?
```
