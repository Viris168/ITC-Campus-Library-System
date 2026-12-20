# UC-15 Return partner item

```text
USE CASE UC-15  Return partner item
Scope         : Campus Library System (Inter-library loans package)
Level         : User goal
Primary actor : Librarian
Supporting    : Partner library (via ILL Hub), Mail relay
Goal          : The Librarian closes the Member's ILL loan, settles or records any
                overdue fine, and dispatches the copy back to the owning Partner
                library via the ILL Hub (R13, R4).

Stakeholders and interests
  Librarian           - wants the local ILL loan closed and return shipping
                        registered in one workflow.
  Member              - wants overdue fines stopped immediately on hand-back and
                        the option to pay online via CampusPay (UC-04).
  Partner library     - wants timely return dispatch tracking through the ILL Hub.
  Library director    - (offstage) wants consortium return SLAs honoured so the
                        university remains in good standing.

Preconditions : A partner item is currently checked out on ILL loan to a Member
                or awaiting return after an expired hold (UC-14 5a).
Minimal guar. : The Member's local ILL loan is closed immediately with today's
                date so fines stop accruing, even if the ILL Hub or Mail relay
                is unreachable.
Success guar. : The local ILL loan is closed, any overdue fine is billed and
                notified (R4, R8), the temporary barcode is deactivated, and
                return dispatch is recorded in the ILL Hub API (R13).
Trigger       : A Member hands back a borrowed partner item (or an uncollected
                hold expires) and the Librarian processes its return dispatch.

Extension points
  partner item overdue : step 4 (used by UC-04 Pay fine <<extend>>)

Main success scenario
  1. Librarian scans the temporary ILL barcode on the returned partner item.
  2. System locates the active ILL loan and closes the Member's loan immediately
     with today as the return date (R2, R13).
  3. Librarian confirms the item's physical condition and packs it for return.
  4. System verifies that the item was returned on or before the ILL due date.
  5. System notifies the Partner library of return dispatch and shipment tracking
     via the ILL Hub API.
  6. System marks the ILL record RETURNED_TO_PARTNER and deactivates the
     temporary local barcode.

Extensions
  4a. The partner item was returned after the due date (R4) - extension point
      "partner item overdue":
      1. System issues an overdue fine of 0.50 per day late against the Member
         (R4, subject to OQ-14 partner fee schedule).
      2. System sends a "fine issued" e-mail to the Member via the Mail relay (R8).
      3. If the Member is present or chooses online settlement, UC-04 Pay fine
         runs via CampusPay.
      Use case rejoins at step 5.
  5a. The ILL Hub API is unreachable:
      1. System keeps the Member's loan closed, marks the ILL dispatch notice
         RETURN_QUEUED, and retries the ILL Hub call automatically in the
         background.
      Use case ends with queued dispatch notice.

Special requirements
  - Closing the Member's ILL loan (step 2) must never block on ILL Hub network
    availability or fine payment (R2).

Business rules
  R2  Loans are closed immediately when the item is handed back.
  R4  Overdue returns incur 0.50 per day; balances above 10.00 block borrowing.
  R8  Fine-issued notices are delivered through the university Mail relay.
  R13 Returned partner items must be closed locally and reported as dispatched
      to the owning Partner library via the ILL Hub API.

Open issues
  OQ-14 Do overdue partner items use the campus 0.50/day rate (R4) or a higher
        consortium penalty rate mandated by the ILL agreement?
```
