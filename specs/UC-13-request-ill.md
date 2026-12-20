# UC-13 Request inter-library loan

```text
USE CASE UC-13  Request inter-library loan
Scope         : Campus Library System (Inter-library loans package)
Level         : User goal
Primary actor : Member (Student or Staff)
Supporting    : University IdP (through UC-11 Authenticate),
                Partner library (via ILL Hub)
Goal          : The Member requests a title not owned by the campus library so a
                partner library in the regional consortium ships a copy (R11).

Stakeholders and interests
  Member              - wants access to specialist titles not held locally, with
                        clear availability feedback and tracking.
  Librarian           - wants requests validated before hitting the consortium
                        quota and linked to an authenticated member record.
  Partner library     - wants well-formed bibliographic and borrower-institution
                        requests over the ILL Hub API.
  Library director    - (offstage) wants consortium borrowing enforced under the
                        same 10.00 fine block (R4) and password-free IdP rule (R10).

Preconditions : The Member holds a university card known to the University IdP.
                The requested title is not owned by the campus library catalogue.
                The Member's outstanding fines do not exceed 10.00 (R4).
Minimal guar. : No ILL request is committed to a partner library without member
                authentication and eligibility verification; if the ILL Hub is
                unreachable, the validated request is safely persisted for retry
                without duplicate submission.
Success guar. : An ILL request record exists in status REQUESTED with a unique
                ILL Hub tracking reference, visible in the Member's account (UC-06).
Trigger       : The Member asks to request an inter-library loan for a title not
                owned by the campus library.

Extension points
  title not available : step 3 (used by UC-12 Request purchase <<extend>>
                        when the Member is Staff)

Main success scenario
  1. Member submits bibliographic details (ISBN or title and author) for an
     inter-library loan and presents the university card.
  2. System authenticates the Member (UC-11 Authenticate, via University IdP)
     and verifies that outstanding fines are not above 10.00 (R4, R10).
  3. System queries the consortium ILL Hub API and confirms that at least one
     partner library holds an available lending copy.
  4. Member confirms the inter-library loan request and pickup building.
  5. System forwards the borrowing request to the Partner library via the ILL
     Hub API with an idempotent request reference.
  6. Partner library (via ILL Hub) acknowledges the request and returns an
     estimated dispatch date.
  7. System records the ILL request as REQUESTED and confirms the reference to
     the Member.

Extensions
  3a. The title is not available in the consortium (no partner library owns a
      lendable copy) - extension point "title not available":
      1. System informs the Member that no consortium partner can supply the
         title (reason TITLE_NOT_IN_CONSORTIUM).
      2. If the authenticated Member is Staff, System offers to submit a purchase
         suggestion instead (UC-12 Request purchase).
      Use case fails.
  5a. The ILL Hub API is unreachable or times out:
      1. System records the request locally as QUEUED_FOR_RETRY with its
         idempotent request reference and schedules automatic retry.
      2. System informs the Member that the request is queued and will be
         forwarded once the ILL Hub responds.
      Use case ends with queued status (rejoins at step 6 upon background retry).

Special requirements
  - Every ILL Hub submission carries an idempotency key so retries after a
    network timeout (5a) never create duplicate shipments.

Business rules
  R4  A member with an outstanding fine above 10.00 cannot request new loans.
  R10 Member identity is verified exclusively through the University IdP.
  R11 Members may request titles not owned locally from regional consortium
      partners via the ILL Hub API.

Open issues
  OQ-12 Is there a separate cap on active ILL requests per member (e.g., max 3
        concurrent ILL items), and do consortium requests incur a shipping fee?
```
