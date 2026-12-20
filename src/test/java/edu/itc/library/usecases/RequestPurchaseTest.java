package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-12 Request purchase (Staff-only; extends UC-13 when unavailable in consortium; gated on OQ-7). */
@Tag("UC-12")
@Tag("R11")
@Disabled("Pending OQ-7: Library Director sign-off on Staff purchase suggestions")
@DisplayName("UC-12 Request purchase")
class RequestPurchaseTest {

    @Test
    @DisplayName("main success scenario: authenticated Staff submits purchase suggestion (directly or from UC-13 3a)")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a authenticated Student rejected with FORBIDDEN")
    void ext2aStudentRoleForbidden() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a title already owned in campus catalogue: suggestion declined with ALREADY_OWNED")
    void ext3aTitleAlreadyOwnedLocally() {
        fail("not implemented");
    }
}
