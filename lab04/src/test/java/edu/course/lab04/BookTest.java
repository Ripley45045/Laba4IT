package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BookTest {

    @Test
    void findsValueByAnotherInstanceWithSameIsbn() {
        Map<Book, String> shelf = new HashMap<>();
        shelf.put(new Book("978-5-00-000001-1", "Effective Java"), "A-12");

        String place = shelf.get(new Book("978-5-00-000001-1", "Другое название"));

        assertEquals("A-12", place);
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book first = new Book("111", "Same title");
        Book second = new Book("222", "Same title");

        assertNotEquals(first, second);
    }

    @Test
    void differentIsbnDoesNotFindValue() {
        Map<Book, String> shelf = new HashMap<>();
        shelf.put(new Book("111", "T"), "A-12");

        assertNull(shelf.get(new Book("222", "T")));
    }

    @Test
    void equalBooksHaveEqualHashCodes() {
        Book first = new Book("111", "One");
        Book second = new Book("111", "Two");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }
}
