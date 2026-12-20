package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-04; scenarios from specs/UC-04-pay-fine.md. */
@Tag("UC-04")
@Tag("R4")
@Tag("R5")
@Tag("R10")
@DisplayName("UC-04 Pay fine")
class PayFineTest {

    @Test
    @DisplayName("main success scenario: selected fines settled via CampusPay and borrowing unblocked")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a IdP rejects card or times out: no fine state modified")
    void ext2aAuthenticationFailed() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a no outstanding fines remain: member informed nothing is owed")
    void ext3aNoOutstandingFines() {
        fail("not implemented");
    }

    @Test
    @DisplayName("5a CampusPay unreachable: nothing charged and fine balance unchanged")
    void ext5aCampusPayUnreachable() {
        fail("not implemented");
    }

    @Test
    @DisplayName("6a CampusPay declines payment: attempt logged and retry offered with idempotent reference")
    void ext6aCampusPayDeclinesPayment() {
        fail("not implemented");
    }

    @Test
    @DisplayName("7a CampusPay confirmation timeout: marked PENDING and polled idempotently")
    void ext7aConfirmationTimeoutMarksPendingAndPollsIdempotently() {
        fail("not implemented");
    }
}
