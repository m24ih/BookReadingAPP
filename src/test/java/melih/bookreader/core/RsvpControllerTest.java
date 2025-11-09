// src/test/java/melih/bookreader/core/RsvpControllerTest.java
package melih.bookreader.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicReference;
import static org.junit.jupiter.api.Assertions.*;

class RsvpControllerTest {

    private RsvpController rsvpController;
    private AtomicReference<String> displayedWord;
    private static final int INITIAL_DELAY = 100;

    @BeforeEach
    void setUp() {
        displayedWord = new AtomicReference<>();
    }

    @Test
    void testStartAndStop() throws InterruptedException {
        rsvpController = new RsvpController(INITIAL_DELAY,
                displayedWord::set,
                () -> "Hello world",
                () -> {},
                () -> {},
                () -> {});

        // Start RSVP
        rsvpController.start();
        assertTrue(rsvpController.isActive(), "Controller should be active after starting.");

        // Allow timer to fire at least once
        Thread.sleep(INITIAL_DELAY + 50);

        // Check first word
        assertEquals("Hello", displayedWord.get(), "First word should be 'Hello'.");

        // Stop RSVP
        rsvpController.stop();
        assertFalse(rsvpController.isActive(), "Controller should be inactive after stopping.");
    }
}
