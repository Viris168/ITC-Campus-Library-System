package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-02; scenarios from specs/UC-02-return-book.md. */
@Tag("UC-02")
@Tag("R2")
@Tag("R3")
@Tag("R4")
@Tag("R6")
@Tag("R8")
@Tag("R10")
@DisplayName("UC-02 Return book")
class ReturnBookTest {

    @Test
    @DisplayName("main success scenario: on-time return closes loan immediately and marks copy AVAILABLE")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a IdP unavailable: loan identified by copy barcode alone and closed immediately")
    void ext2aIdpUnavailableClosesLoanByCopyOnly() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a copy has no open loan: logged for Librarian inspection")
    void ext3aCopyHasNoOpenLoan() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3b member reports damaged copy: loan closed and copy flagged for Librarian withdrawal")
    void ext3bDamagedCopyFlaggedNotAvailable() {
        fail("not implemented");
    }

    @Test
    @DisplayName("5a late return issues 0.50/day fine, sends fine email, and triggers fine outstanding extension")
    void ext5aLateReturnIssuesFineEmailsAndOffersPayment() {
        fail("not implemented");
    }

    @Test
    @DisplayName("6a waiting reservation holds copy 3 days and sends reservation-ready email")
    void ext6aWaitingReservationHoldsCopyAndNotifiesMember() {
        fail("not implemented");
    }
}
