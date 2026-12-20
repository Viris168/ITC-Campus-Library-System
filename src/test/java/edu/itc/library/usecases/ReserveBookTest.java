package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-03 Reserve book (R3, R10). */
@Tag("UC-03")
@Tag("R3")
@Tag("R10")
@DisplayName("UC-03 Reserve book")
class ReserveBookTest {

    @Test
    @DisplayName("main success scenario: authenticated member joins reservation queue for on-loan title")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a authentication fails via University IdP: reservation refused")
    void ext2aAuthenticationFailed() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a copy currently available on shelf: reservation refused and direct borrowing suggested")
    void ext3aCopyCurrentlyAvailableOnShelf() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a member already holds an active reservation or loan for the same title")
    void ext4aDuplicateReservationBySameMember() {
        fail("not implemented");
    }
}
