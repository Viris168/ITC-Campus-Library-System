package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-08 Extend loan (R7). */
@Tag("UC-08")
@Tag("R7")
@DisplayName("UC-08 Extend loan")
class ExtendLoanTest {

    @Test
    @DisplayName("main success scenario: Librarian extends active loan due date and records reason")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a blank or missing extension reason is rejected")
    void ext3aMissingReasonRejected() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a loan with waiting reservation by another member cannot be extended")
    void ext4aCopyReservedByAnotherMemberCannotBeExtended() {
        fail("not implemented");
    }
}
