# UC-14 Receive partner item

```text
USE CASE UC-14  Receive partner item
Scope         : Campus Library System (Inter-library loans package)
Level         : User goal
Primary actor : Librarian
Supporting    : Partner library (via ILL Hub), Mail relay
Goal          : The Librarian logs arrival of a shipped partner copy, places it
                on a pickup hold for the requesting Member, and notifies the
                Member by e-mail (R12, R8).

Stakeholders and interests
  Librarian           - wants fast barcode/reference intake and damaged-in-transit
                        items quarantined before a member takes them home.
  Member              - wants prompt e-mail notification as soon as the shipped
                        book is ready at the pickup desk.
  Partner library     - wants receipt confirmation and condition tracking logged
                        in the ILL Hub API.

Preconditions : The Librarian is signed in at a desk terminal.
                An open ILL request in status REQUESTED or IN_TRANSIT exists.
Minimal guar. : Every physical parcel logged at the desk is tied either to an
                ILL request hold or to an exception record for consortium return.
Success guar. : The partner item is recorded as HELD_FOR_PICKUP (held 3 days, R3),
                receipt is acknowledged to the Partner library via the ILL Hub,
                and an arrival e-mail is queued via the Mail relay (R8, R12).
Trigger       : A courier parcel from a consortium partner library arrives at the
                campus library desk and the Librarian scans its ILL manifest.

Main success scenario
  1. Librarian enters or scans the ILL Hub tracking reference on the arrived item.
  2. System locates the matching open ILL request and displays the requesting
     Member and partner-assigned due date.
  3. Librarian inspects the physical copy and confirms it is in good condition.
  4. System acknowledges receipt to the Partner library via the ILL Hub API.
  5. System assigns a temporary local circulation barcode, places the item on a
     3-day pickup hold for the requesting Member (R3), and updates status to
     HELD_FOR_PICKUP.
  6. System sends an "ILL item ready for pickup" e-mail to the Member through
     the Mail relay (R8, R12).
  7. System prints/displays the hold-shelf slip details for the Librarian.

Extensions
  2a. The tracking reference does not match any open ILL request:
      1. System logs an unmatched parcel incident for consortium reconciliation
         and refuses intake with reason UNKNOWN_ILL_REFERENCE.
      Use case fails.
  3a. The partner item arrives damaged in transit:
      1. Librarian records transit damage notes.
      2. System reports transit damage to the Partner library via the ILL Hub API,
         marks the item QUARANTINED_FOR_RETURN (never charging the local Member),
         and notifies the Member via the Mail relay.
      Use case fails.
  5a. The Member does not collect the item within the 3-day hold window (R3):
      1. Scheduled expiry check marks the hold EXPIRED and queues the item for
         UC-15 Return partner item so it returns promptly to the owning library.
      Use case ends.

Special requirements
  - Receipt confirmation (step 4) and local hold placement (step 5) succeed even
    if the Mail relay is temporarily unavailable; the notification e-mail is
    queued for retry.

Business rules
  R3  Items held for pickup are reserved for 3 days.
  R8  Arrival notifications are sent via the university Mail relay.
  R12 Arrived partner items must be acknowledged to the ILL Hub and trigger a
      pickup notification to the requesting Member.

Open issues
  OQ-13 Does the consortium allow a 5-day pickup hold for ILL items instead of
        the standard 3-day local hold (R3), given shipping turnaround times?
```
