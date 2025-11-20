package testingTutorial;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

/**
 * Tests comparing IdentityHashMap and HashMap behavior regarding key equality.
 */
public class TestMaps {

    /**
     * IdentityHashMap uses reference equality (==) instead of equals().
     * We assume it behaves like a normal Map, so the test FAILS on purpose.
     */
    @Test
    void identityHashMapShouldBehaveLikeNormalMapButDoesNot() {
        Map<String, String> map = new IdentityHashMap<>();

        // Two equal() keys but different references
        String k1 = new String("key");
        String k2 = new String("key");

        assumeTrue(k1.equals(k2));

        map.put(k1, "value");

        // Expected by "normal" Map contract: should return "value"
        // IdentityHashMap returns null, so this assertion FAILS.
        assertEquals("value", map.get(k2),
                "IdentityHashMap violates Map contract by using reference equality");
    }

    /**
     * HashMap correctly uses equals() for key comparison.
     * This test should PASS.
     */
    @Test
    void hashMapRespectsContractForEqualKeys() {
        Map<String, String> map = new HashMap<>();

        String k1 = new String("key");
        String k2 = new String("key");

        assumeTrue(k1.equals(k2));

        map.put(k1, "value");

        assertEquals("value", map.get(k2),
                "HashMap should retrieve the value using an equal key");
    }
}
