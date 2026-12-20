package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-16; scenarios from specs/UC-16-lend-copy-to-partner.md. */
@Tag("UC-16")
@Tag("R14")
@DisplayName("UC-16 Lend copy to partner")
class LendCopyToPartnerTest {

    @Test
    @DisplayName("main success scenario: available unreserved copy allocated to Partner library via ILL Hub")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a all copies on loan, reserved locally, or reference-only: declined with COPY_NOT_AVAILABLE")
    void ext2aCopyNotAvailableOrReservedLocally() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a Partner library keeps copy past due date: overdue recall notice dispatched via ILL Hub")
    void ext4aPartnerOverdueAlert() {
        fail("not implemented");
    }
}
