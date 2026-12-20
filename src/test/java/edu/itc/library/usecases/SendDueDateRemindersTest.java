package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Test plan for UC-10 Send due-date reminders (R8), tested deterministically via java.time.Clock.fixed. */
@Tag("UC-10")
@Tag("R8")
@DisplayName("UC-10 Send due-date reminders")
class SendDueDateRemindersTest {

    @Test
    @DisplayName("main success scenario: fixed Clock two days before due date dispatches reminder via Mail relay")
    void mainSuccessScenario() {
        fail("not implemented");
    }

    @Test
    @DisplayName("3a no active loans due in two days: no emails sent")
    void ext3aNoLoansDueInTwoDaysSendsNothing() {
        fail("not implemented");
    }

    @Test
    @DisplayName("4a Mail relay unavailable: reminder queued for retry without failing batch job")
    void ext4aMailRelayUnavailableQueuesForRetry() {
        fail("not implemented");
    }
}
