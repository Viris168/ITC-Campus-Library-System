package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-11 Authenticate (R1, R10). */
@Tag("UC-11")
@Tag("R1")
@Tag("R10")
@DisplayName("UC-11 Authenticate")
class AuthenticateTest {

    @Test
    @DisplayName("main success scenario: University IdP validates card token without storing password locally")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a University IdP rejects expired, unknown, or blocked card with CARD_REJECTED")
    void ext2aIdpRejectsInvalidOrExpiredCard() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2b University IdP times out and returns IDP_UNAVAILABLE")
    void ext2bIdpUnreachableFailsSafely() {
        fail("not implemented");
    }
}
