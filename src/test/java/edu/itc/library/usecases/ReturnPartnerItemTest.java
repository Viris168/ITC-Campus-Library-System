package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-15; scenarios from specs/UC-15-return-partner-item.md. */
@Tag("UC-15")
@Tag("R13")
@Tag("R4")
@Tag("R8")
@DisplayName("UC-15 Return partner item")
class ReturnPartnerItemTest {

    @Test
    @DisplayName("main success scenario: Member ILL loan closed immediately and return dispatch reported to ILL Hub")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a partner item overdue: 0.50/day fine issued, email sent, and UC-04 Pay fine offered")
    void ext4aPartnerItemOverdue() {
        fail("not implemented");
    }

    @Test
    @DisplayName("5a ILL Hub unreachable: Member loan stays closed and return dispatch notice queued for retry")
    void ext5aHubUnreachableQueuesReturnNotice() {
        fail("not implemented");
    }
}
