# UC-04 Pay fine

```text
USE CASE UC-04  Pay fine
Scope         : Campus Library System (system use case)
Level         : User goal
Primary actor : Member (Student or Staff)
Supporting    : University IdP (through UC-11 Authenticate), CampusPay
Goal          : The Member settles outstanding fines online, so borrowing is
                allowed again (R4, R5).

Stakeholders and interests
  Member              - wants to pay once, be charged the right amount only once,
                        and be able to borrow again right away.
  Librarian           - wants paid fines to disappear from the Member's account
                        without manual work.
  CampusPay           - wants a clear amount and a reference it can match to the
                        payment.
  Library director    - (offstage) wants no card data stored by the library and
                        every payment traceable to a CampusPay transaction.

Preconditions : The Member has at least one outstanding fine.
Minimal guar. : A fine is never marked paid without a confirmation from CampusPay,
                and the Member is never charged twice for the same fine. The
                library stores no card data.
Success guar. : The selected fines are marked paid with the CampusPay transaction
                reference. If the Member now owes 10.00 or less, the Member can
                borrow again (R4).
Trigger       : The Member asks to pay a fine, either directly or from UC-02 Return
                book at the extension point "fine outstanding".

Main success scenario
  1. Member asks to pay outstanding fines.
  2. System authenticates the Member (UC-11 Authenticate, via University IdP).
  3. System lists the Member's outstanding fines and their total.
  4. Member selects the fines to pay.
  5. System asks CampusPay for a payment of the selected total, with a payment
     reference.
  6. Member pays the amount with CampusPay.
  7. System receives the payment confirmation from CampusPay.
  8. System marks the selected fines paid and records the CampusPay reference.
  9. System confirms the payment and tells the Member the amount still owed.

Extensions
  2a. The IdP rejects the card or does not answer:
      1. System refuses with reason CARD_REJECTED or IDP_UNAVAILABLE.
      Use case fails; no fine changes.
  3a. The Member has no outstanding fine (already paid, or waived by a
      Librarian with UC-09):
      1. System tells the Member that nothing is owed.
      Use case ends.
  5a. CampusPay cannot be reached:
      1. System tells the Member that online payment is unavailable and to try
         again later.
      Use case fails; nothing is charged and no fine changes.
  6a. CampusPay declines the payment:
      1. System records the declined attempt and tells the Member.
      2. System offers to try again.
      Use case rejoins at step 5, or fails if the Member stops.
  7a. No confirmation arrives from CampusPay within the time limit:
      1. System marks the payment PENDING and does not mark any fine paid.
      2. System asks CampusPay for the status with the same payment reference,
         later, until it gets an answer.
      Use case rejoins at step 8 when CampusPay confirms, or fails when it
      reports the payment as not made.

Special requirements
  - Card details are entered with CampusPay only; the library never sees them.
  - The same payment reference is reused for every retry of one payment, so
    CampusPay cannot charge twice.

Business rules
  R4  A member with an outstanding fine above 10.00 cannot borrow.
  R5  Fines are paid online through CampusPay.

Open issues
  OQ-5 Can a fine be paid in cash at the desk (recorded by a Librarian)? Not in
       R1-R10; if yes, it becomes an extension of this use case.
  OQ-6 May the Member pay part of one fine, or only whole fines? (Assumed: whole
       fines only.)
```
