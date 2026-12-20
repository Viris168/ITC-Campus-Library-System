Feature: UC-01 Borrow book
  As a Member
  I want to borrow a copy with my university card
  So that I can take it home with a known due date

  # Preconditions of UC-01 (specs/UC-01-borrow-book.md)
  Background:
    Given member "s1234" holds a university card
    And copy "C-778" of "Clean Code" is in the catalogue

  Scenario: Main success scenario
    Given the IdP authenticates card "s1234"
    And "s1234" owes 10.00 in outstanding fines
    And copy "C-778" is AVAILABLE and not reserved
    When "s1234" presents the card and borrows copy "C-778"
    Then a loan for "C-778" to "s1234" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN
    And "s1234" is told the due date

  Scenario: 2a IdP rejects the card
    Given the IdP rejects card "s1234"
    When "s1234" presents the card and borrows copy "C-778"
    Then the loan is refused with reason CARD_REJECTED
    And no loan for "C-778" exists
    And copy "C-778" is still AVAILABLE

  Scenario: 2b IdP does not answer
    Given the IdP does not answer
    When "s1234" presents the card and borrows copy "C-778"
    Then the loan is refused with reason IDP_UNAVAILABLE
    And copy "C-778" is still AVAILABLE

  Scenario: 3a Outstanding fine above the limit
    Given the IdP authenticates card "s1234"
    And "s1234" owes 12.50 in outstanding fines
    When "s1234" presents the card and borrows copy "C-778"
    Then the loan is refused with reason FINE_LIMIT
    And "s1234" is told that 12.50 is owed
    And "s1234" is offered to pay the fine
    And copy "C-778" is still AVAILABLE

  Scenario: 4a Copy reserved for another member
    Given the IdP authenticates card "s1234"
    And "s1234" owes 0.00 in outstanding fines
    And copy "C-778" is held for a reservation of "s9999"
    When "s1234" presents the card and borrows copy "C-778"
    Then the loan is refused with reason RESERVED
    And copy "C-778" is still held for "s9999"

  Scenario: 4b Copy reserved for the same member
    Given the IdP authenticates card "s1234"
    And "s1234" owes 0.00 in outstanding fines
    And copy "C-778" is held for a reservation of "s1234"
    When "s1234" presents the card and borrows copy "C-778"
    Then the reservation of "s1234" is marked fulfilled
    And a loan for "C-778" to "s1234" exists with due date 28 days from today
    And copy "C-778" is marked ON_LOAN

  Scenario: 4c Copy not available
    Given the IdP authenticates card "s1234"
    And "s1234" owes 0.00 in outstanding fines
    And copy "C-778" is ON_LOAN to "s5555"
    When "s1234" presents the card and borrows copy "C-778"
    Then the loan is refused with reason NOT_AVAILABLE
    And copy "C-778" is still on loan to "s5555"
