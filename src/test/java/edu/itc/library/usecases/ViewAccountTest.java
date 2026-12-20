package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-06 View my account (R9, R10). */
@Tag("UC-06")
@Tag("R9")
@Tag("R10")
@DisplayName("UC-06 View my account")
class ViewAccountTest {

    @Test
    @DisplayName("main success scenario: authenticated member views active loans, reservations, ILL requests, and fines")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a unauthenticated visitor or rejected card refused access to account view")
    void ext2aAuthenticationFailed() {
        fail("not implemented");
    }
}
