package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Эксперименты: коллизии и изменяемый ключ. Ключи этого файла используются только в тестах. */
class HashMapExperimentsTest {

    /** Тестовый ключ с намеренно одинаковым hashCode: равенство определяется только полем id. */
    private static final class CollidingKey {
        private final String id;

        CollidingKey(String id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof CollidingKey other && id.equals(other.id);
        }

        @Override
        public int hashCode() {
            return 42;
        }
    }

    /** Учебный ИЗМЕНЯЕМЫЙ ключ: поле name участвует в equals и hashCode. Так делать нельзя. */
    private static final class MutableKey {
        private String name;

        MutableKey(String name) {
            this.name = name;
        }

        void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof MutableKey other && name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    @Test
    void unequalKeysWithSameHashCodeKeepDifferentValues() {
        CollidingKey a = new CollidingKey("a");
        CollidingKey b = new CollidingKey("b");
        Map<CollidingKey, String> map = new HashMap<>();

        map.put(a, "value-a");
        map.put(b, "value-b");

        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, b);
        assertEquals(2, map.size());
        assertEquals("value-a", map.get(new CollidingKey("a")));
        assertEquals("value-b", map.get(new CollidingKey("b")));
    }

    @Test
    void collisionDoesNotMakeKeysLogicallyEqual() {
        assertNotEquals(new CollidingKey("a"), new CollidingKey("b"));
        assertTrue(new CollidingKey("a").equals(new CollidingKey("a")));
    }

    @Test
    void collidingKeyCanBeRemovedWithoutAffectingNeighbour() {
        Map<CollidingKey, String> map = new HashMap<>();
        map.put(new CollidingKey("a"), "value-a");
        map.put(new CollidingKey("b"), "value-b");

        map.remove(new CollidingKey("a"));

        assertEquals(1, map.size());
        assertNull(map.get(new CollidingKey("a")));
        assertEquals("value-b", map.get(new CollidingKey("b")));
    }

    @Test
    void mutatingKeyFieldBreaksLookup() {
        MutableKey key = new MutableKey("before");
        Map<MutableKey, String> map = new HashMap<>();
        map.put(key, "value");
        assertEquals("value", map.get(key));

        key.setName("after");

        // хеш изменился: запись лежит в «старой» корзине
        assertNull(map.get(key));
        // старое значение ключа тоже не находит запись: equals уже не совпадает
        assertNull(map.get(new MutableKey("before")));
        // запись по-прежнему занимает место в карте
        assertEquals(1, map.size());
        assertTrue(map.containsValue("value"));
    }
}
