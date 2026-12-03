package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IssueRegistryTest {

    @Test
    void newRegistryIsEmpty() {
        assertEquals(0, new IssueRegistry().size());
    }

    @Test
    void twoDifferentInstancesOfEqualKeyFindSameValue() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = new ProjectTask("Prepare release", 8);
        registry.put(new IssueId("LAB", 4), task);

        Optional<ProjectTask> found = registry.get(new IssueId("LAB", 4));

        assertEquals(Optional.of(task), found);
    }

    @Test
    void putWithEqualKeyReplacesValueAndKeepsSize() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask first = new ProjectTask("Old", 1);
        ProjectTask second = new ProjectTask("New", 2);

        Optional<ProjectTask> previousFirst = registry.put(new IssueId("LAB", 4), first);
        Optional<ProjectTask> previousSecond = registry.put(new IssueId("LAB", 4), second);

        assertTrue(previousFirst.isEmpty());
        assertEquals(Optional.of(first), previousSecond);
        assertEquals(1, registry.size());
        assertEquals(Optional.of(second), registry.get(new IssueId("LAB", 4)));
    }

    @Test
    void getReturnsEmptyForMissingKey() {
        assertTrue(new IssueRegistry().get(new IssueId("LAB", 1)).isEmpty());
    }

    @Test
    void removeDeletesValueAndReturnsIt() {
        IssueRegistry registry = new IssueRegistry();
        ProjectTask task = new ProjectTask("Task", 3);
        registry.put(new IssueId("LAB", 1), task);

        Optional<ProjectTask> removed = registry.remove(new IssueId("LAB", 1));

        assertEquals(Optional.of(task), removed);
        assertEquals(0, registry.size());
        assertFalse(registry.containsKey(new IssueId("LAB", 1)));
    }

    @Test
    void removeOfMissingKeyReturnsEmptyAndKeepsSize() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), new ProjectTask("Task", 3));

        assertTrue(registry.remove(new IssueId("LAB", 2)).isEmpty());
        assertEquals(1, registry.size());
    }

    @Test
    void containsKeyWorksForEqualKey() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), new ProjectTask("Task", 3));

        assertTrue(registry.containsKey(new IssueId("LAB", 1)));
        assertFalse(registry.containsKey(new IssueId("LAB", 2)));
    }

    @Test
    void sizeCountsDistinctKeys() {
        IssueRegistry registry = new IssueRegistry();
        registry.put(new IssueId("LAB", 1), new ProjectTask("A", 1));
        registry.put(new IssueId("LAB", 2), new ProjectTask("B", 1));
        registry.put(new IssueId("APP", 1), new ProjectTask("C", 1));

        assertEquals(3, registry.size());
    }

    @Test
    void putRejectsNulls() {
        IssueRegistry registry = new IssueRegistry();

        assertThrows(NullPointerException.class, () -> registry.put(null, new ProjectTask("A", 1)));
        assertThrows(NullPointerException.class, () -> registry.put(new IssueId("LAB", 1), null));
    }
}
