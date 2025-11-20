package testingTutorial;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Collections.unmodifiableList behavior.
 */
public class TestUnmodifiableLists {

    /**
     * add() on an unmodifiable list should throw UnsupportedOperationException.
     */
    @Test
    void addingToUnmodifiableListShouldThrowException() {
        List<String> original = new ArrayList<>();
        original.add("A");

        List<String> unmodifiable = Collections.unmodifiableList(original);

        assertThrows(UnsupportedOperationException.class, () -> {
            unmodifiable.add("B");
        }, "add() should throw UnsupportedOperationException");
    }

    /**
     * Iteration over an unmodifiable list should still be possible.
     */
    @Test
    void canIterateOverUnmodifiableList() {
        List<String> original = new ArrayList<>();
        original.add("A");
        original.add("B");
        original.add("C");

        List<String> unmodifiable = Collections.unmodifiableList(original);

        assertDoesNotThrow(() -> {
            int count = 0;
            for (String s : unmodifiable) {
                count++;
            }
            assertEquals(3, count, "Should iterate through all elements");
        });
    }
}
