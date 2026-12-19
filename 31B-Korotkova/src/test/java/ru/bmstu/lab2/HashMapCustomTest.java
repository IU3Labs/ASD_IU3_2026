package ru.bmstu.lab2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HashMapCustomTest {
    @Test void shouldStartEmpty() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        assertEquals(0, map.size());
        assertEquals(16, map.capacity());
    }
    @Test void shouldInsertAndRetrieve() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(1, "test");
        assertEquals("test", map.get(1));
    }
    @Test void shouldReplaceExisting() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(1, "old");
        map.put(1, "new");
        assertEquals("new", map.get(1));
        assertEquals(1, map.size());
    }
    @Test void shouldReturnNullForMissing() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        assertNull(map.get(2));
        assertFalse(map.containsKey(2));
    }
    @Test void shouldHandleNullValue() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(1, null);
        assertTrue(map.containsKey(1));
        assertNull(map.get(1));
    }
    @Test void shouldRejectNullKey() {
        assertThrows(NullPointerException.class, () -> new HashMapCustom<Integer, String>().put(null, "x"));
    }
    @Test void shouldPreserveChainAfterDeletion() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(1, "a");
        map.put(17, "b");
        assertTrue(map.remove(1));
        assertEquals("b", map.get(17));
        assertFalse(map.containsKey(1));
    }
    @Test void shouldReuseDeletedSlots() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(1, "a");
        map.remove(1);
        map.put(17, "b");
        assertEquals("b", map.get(17));
        assertEquals(1, map.size());
    }
    @Test void shouldRejectMissingRemoval() {
        assertFalse(new HashMapCustom<Integer, String>().remove(1));
    }
    @Test void shouldRehashWhenLoadExceeded() {
        HashMapCustom<Integer, Integer> map = new HashMapCustom<>();
        for (int i = 0; i < 1000; i++) {
            map.put(i, i);
        }
        assertTrue(map.capacity() >= 1000 / 0.75);
        for (int i = 0; i < 1000; i++) {
            assertEquals(i, map.get(i));
        }
    }
    @Test void shouldHandleMinimumHash() {
        HashMapCustom<Integer, String> map = new HashMapCustom<>();
        map.put(Integer.MIN_VALUE, "min");
        assertEquals("min", map.get(Integer.MIN_VALUE));
    }
    @Test void shouldCleanTombstones() {
        HashMapCustom<Integer, Integer> map = new HashMapCustom<>();
        for (int i = 0; i < 12; i++) {
            map.put(i, i);
            map.remove(i);
        }
        map.put(13, 13);
        assertEquals(13, map.get(13));
        assertEquals(1, map.size());
    }
}
