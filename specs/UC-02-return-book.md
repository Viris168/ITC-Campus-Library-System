# UC-02 Return book

```text
USE CASE UC-02  Return book
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member (Student or Staff)
Supporting    : University IdP (through UC-11 Authenticate), Mail relay
Goal          : The Member hands back a borrowed copy and the loan is closed
                immediately (R2).

Stakeholders and interests
  Member              - wants the loan closed at once, so no fine keeps growing,
                        and wants proof that the copy was returned.
  Librarian           - wants damaged copies flagged before they go back on
                        the shelf.
  Member who reserved - wants to know as soon as the reserved book is back (R3).
  Library director    - (offstage) wants fines issued automatically (R4) and
                        fewer phone calls about "is my book back yet".

Preconditions : The copy is on loan (ON_LOAN).
Minimal guar. : A copy that is handed back is never untracked: either its loan is
                closed, or the copy is recorded for a Librarian to follow up.
                A fine is only issued for days actually late (R4).
Success guar. : The loan is closed with today as the return date. The copy is
                AVAILABLE, or held for the first reservation of the book (R3).
                Any late fine is recorded and the Member is notified (R8).
Trigger       : The Member hands a borrowed copy back at a desk terminal or a
                self-service kiosk.

Extension points
  fine outstanding : step 5 (used by UC-04 Pay fine <<extend>>)

Main success scenario
  1. Member presents the university card and the borrowed copy.
  2. System authenticates the Member (UC-11 Authenticate, via University IdP).
  3. System finds the open loan of the copy.
  4. System closes the loan with today as the return date (R2).
  5. System verifies that the return is not after the due date.
  6. System marks the copy AVAILABLE.
  7. System confirms the return to the Member.

Extensions
  2a. The IdP rejects the card or does not answer:
      1. System identifies the loan from the copy alone; a return is never
         refused, so the loan stops growing a fine (R2, R4).
      Use case rejoins at step 3.
  3a. The copy has no open loan (not borrowed, or unknown barcode):
      1. System records the copy for a Librarian to check.
      Use case fails.
  3b. The Member reports the copy as damaged:
      1. System records the damage on the copy for a Librarian, who decides
         whether to withdraw it (UC-07 Manage catalogue, R6).
      2. At step 6 the copy is not made available.
      Use case rejoins at step 4.
  5a. The return is late (R4) - extension point "fine outstanding":
      1. System issues a fine of 0.50 per day late.
      2. System sends a "fine issued" e-mail to the Member through the Mail
         relay (R8).
      3. System offers to pay the fine now; if the Member accepts, UC-04 Pay fine
         runs.
      Use case rejoins at step 6.
  6a. The book has a waiting reservation (R3):
      1. System holds the copy for the first member in the reservation queue for
         3 days.
      2. System sends a "reservation ready" e-mail to that member through the
         Mail relay (R8).
      Use case rejoins at step 7.

Special requirements
  - The loan is closed in step 4 even when the Mail relay or CampusPay is down;
    e-mails are retried later.

Business rules
  R2  The loan is closed immediately when the copy is returned.
  R3  A reserved book is held for 3 days for the member who reserved it.
  R4  Late returns cost 0.50 per day.
  R8  Fine-issued and reservation-ready notices are sent by e-mail through the
      Mail relay.

Open issues
  OQ-3 Is the day of return counted as a late day? (Assumed: days late =
       return date minus due date; returning on the due date costs nothing.)
  OQ-4 Does a damaged copy also cost the Member something? Not in R1-R10.
```
