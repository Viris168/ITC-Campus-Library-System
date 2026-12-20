package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-01; scenarios from specs/UC-01-borrow-book.md and UC-01-borrow-book.feature. */
@Tag("UC-01")
@Tag("R1")
@Tag("R3")
@Tag("R4")
@Tag("R10")
@DisplayName("UC-01 Borrow book")
class BorrowBookTest {

    @Test
    @DisplayName("main success scenario: authenticated member within fine limit borrows available copy")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a IdP rejects card with CARD_REJECTED")
    void ext2aCardRejected() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2b IdP does not answer and fails safely with IDP_UNAVAILABLE")
    void ext2bIdpUnavailable() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a outstanding fine above 10.00 blocks borrowing with FINE_LIMIT")
    void ext3aFineAboveLimit() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a copy held for another member's reservation refused with RESERVED")
    void ext4aCopyReservedForAnotherMember() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4b copy held for same member fulfills reservation and creates loan")
    void ext4bCopyReservedForSameMember() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4c copy already on loan or withdrawn refused with NOT_AVAILABLE")
    void ext4cCopyNotAvailable() {
        fail("not implemented");
    }
}
