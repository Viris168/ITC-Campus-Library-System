package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-07 Manage catalogue (R6). */
@Tag("UC-07")
@Tag("R6")
@DisplayName("UC-07 Manage catalogue")
class ManageCatalogueTest {

    @Test
    @DisplayName("main success scenario: Librarian adds new title and physical copies to catalogue")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a Librarian updates bibliographic metadata of an existing title")
    void ext3aUpdateExistingTitleDetails() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a Librarian withdraws damaged copy so it can no longer be borrowed")
    void ext4aWithdrawDamagedCopy() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4b copy currently ON_LOAN cannot be withdrawn until returned")
    void ext4bCannotWithdrawCopyCurrentlyOnLoan() {
        fail("not implemented");
    }
}
