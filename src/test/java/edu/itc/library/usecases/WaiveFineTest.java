package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-09 Waive fine (R4, R7). */
@Tag("UC-09")
@Tag("R4")
@Tag("R7")
@DisplayName("UC-09 Waive fine")
class WaiveFineTest {

    @Test
    @DisplayName("main success scenario: Librarian waives unpaid fine with recorded reason and restores borrowing")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a blank or missing waiver reason is rejected")
    void ext3aMissingReasonRejected() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a fine already paid or waived cannot be waived again")
    void ext4aFineAlreadyPaidOrWaived() {
        fail("not implemented");
    }
}
