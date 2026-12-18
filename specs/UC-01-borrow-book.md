# UC-01 Borrow book

```text
USE CASE UC-01  Borrow book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member (Student or Staff)
Supporting    : University IdP (through UC-11 Authenticate)
Goal          : The Member takes a copy home on loan with a known due date.

Stakeholders and interests
  Member              - wants the copy quickly, with a clear due date, and is not
                        blocked without a stated reason.
  Librarian           - wants every copy that leaves the building tied to a loan
                        and a member, so it can be traced and recalled.
  Member who reserved - wants a copy held for them (R3) not to be lent to
                        someone else.
  Library director    - (offstage) wants self-service borrowing that needs no
                        staff, and the fine limit (R4) enforced every time.
  University          - (offstage) wants no password stored by the library (R10).

Preconditions : The Member holds a university card known to the University IdP.
                The copy is recorded in the catalogue (UC-07).
Minimal guar. : No loan is created and the copy status is unchanged unless every
                check of steps 2-4 passes. A refused Member is told the reason.
Success guar. : A loan links the Member and the copy, with the borrow date and the
                due date. The copy is ON_LOAN. The loan is visible in the Member's
                account (UC-06) and counts for the due-date reminder (UC-10).
Trigger       : The Member presents a copy and the university card at a desk
                terminal or a self-service kiosk.

Main success scenario
  1. Member presents the university card and the copy to borrow.
  2. System authenticates the Member (UC-11 Authenticate, via University IdP).
  3. System verifies that the Member's outstanding fines are not above 10.00 (R4).
  4. System verifies that the copy is available and not held for another
     member's reservation (R3).
  5. System creates a loan for the Member and the copy, with today as the borrow
     date and the due date at the end of the loan period.
  6. System marks the copy ON_LOAN.
  7. System confirms the loan and tells the Member the due date.

Extensions
  2a. The IdP rejects the card (unknown, expired or blocked):
      1. System refuses the loan with reason CARD_REJECTED.
      Use case fails.
  2b. The IdP does not answer:
      1. System refuses the loan with reason IDP_UNAVAILABLE and asks the Member
         to try again later.
      Use case fails.
  3a. The Member's outstanding fines are above 10.00 (R4):
      1. System refuses the loan with reason FINE_LIMIT and tells the Member the
         amount owed.
      2. System offers to pay the fine now (UC-04 Pay fine).
      Use case fails; the Member may start again after paying.
  4a. The copy is held for another member's reservation (R3, held 3 days):
      1. System refuses the loan with reason RESERVED.
      2. The copy stays held for the other member.
      Use case fails.
  4b. The copy is held for this Member's own reservation (R3):
      1. System marks the reservation as fulfilled.
      Use case rejoins at step 5.
  4c. The copy is not available (already ON_LOAN, or withdrawn):
      1. System refuses the loan with reason NOT_AVAILABLE.
      Use case fails.

Special requirements
  - At a self-service kiosk the decision (step 7, or a refusal) is given within
    3 seconds of step 1 in 95% of loans.
  - A refusal always states its reason in plain words, so the Member knows
    whether to pay a fine, wait, or ask a Librarian.

Business rules
  R3  A reserved book is held for 3 days for the member who reserved it.
  R4  A member with an outstanding fine above 10.00 cannot borrow
      (exactly 10.00 is still allowed).
  R10 Identity is always checked through the University IdP; the library
      stores no password.

Open issues
  OQ-1 The loan period is not stated in R1-R10. The specs and the Gherkin assume
       28 days for every member until the director confirms it (do students and
       staff get different periods?).
  OQ-2 R1-R10 give no limit on the number of open loans per member. Is there one?
```
