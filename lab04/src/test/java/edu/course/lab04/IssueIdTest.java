package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IssueIdTest {

    @Test
    void equalKeysAreEqualAndHaveSameHashCode() {
        IssueId first = new IssueId("LAB", 4);
        IssueId second = new IssueId("LAB", 4);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentKeysAreNotEqual() {
        assertNotEquals(new IssueId("LAB", 4), new IssueId("LAB", 5));
        assertNotEquals(new IssueId("LAB", 4), new IssueId("APP", 4));
    }

    @Test
    void equalsReturnsFalseForNull() {
        assertFalse(new IssueId("LAB", 4).equals(null));
    }

    @Test
    void equalsReturnsFalseForObjectOfAnotherType() {
        assertFalse(new IssueId("LAB", 4).equals("LAB-4"));
    }

    @Test
    void equalsIsReflexive() {
        IssueId id = new IssueId("LAB", 4);

        assertTrue(id.equals(id));
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(NullPointerException.class, () -> new IssueId(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId(" ", 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("LAB", 0));
    }

    @Test
    void toStringShowsProjectAndNumber() {
        assertEquals("LAB-4", new IssueId("LAB", 4).toString());
    }
}
