package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-14; scenarios from specs/UC-14-receive-partner-item.md. */
@Tag("UC-14")
@Tag("R12")
@Tag("R8")
@DisplayName("UC-14 Receive partner item")
class ReceivePartnerItemTest {

    @Test
    @DisplayName("main success scenario: receipt confirmed to ILL Hub, held 3 days for Member, arrival email sent")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("2a tracking reference matches no open ILL request: rejected with UNKNOWN_ILL_REFERENCE")
    void ext2aUnknownIllRequestReference() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a partner item arrives damaged in transit: reported to ILL Hub and quarantined")
    void ext3aDamagedInTransit() {
        fail("not implemented");
    }

    @Test
    @DisplayName("5a 3-day pickup hold expires uncollected: marked EXPIRED and queued for return to partner")
    void ext5aHoldExpiredUncollected() {
        fail("not implemented");
    }
}
