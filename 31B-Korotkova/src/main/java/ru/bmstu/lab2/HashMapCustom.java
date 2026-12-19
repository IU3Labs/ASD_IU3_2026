package ru.bmstu.lab2;

import java.util.Objects;

/** Hash table with linear probing, tombstones and resize at load factor 0.75. */
public final class HashMapCustom<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final double MAX_LOAD = 0.75;
    private static final Object DELETED = new Object();
    private Object[] keys = new Object[INITIAL_CAPACITY];
    private Object[] values = new Object[INITIAL_CAPACITY];
    private int size;
    private int occupied;

    /** Inserts or replaces a value. Null keys are not supported. */
    public void put(K key, V value) {
        Objects.requireNonNull(key);
        int existing = locate(key);
        if (existing >= 0) {
            values[existing] = value;
            return;
        }
        if (size + 1 > capacity() * MAX_LOAD) {
            resize(capacity() * 2);
        } else if (occupied + 1 > capacity() * MAX_LOAD) {
            resize(capacity());
        }
        insert(key, value);
    }

    /** Returns the value for the key or null if absent. */
    @SuppressWarnings("unchecked")
    public V get(K key) {
        int i = locate(Objects.requireNonNull(key));
        return i < 0 ? null : (V) values[i];
    }

    /** Checks whether the key exists, including keys mapped to null. */
    public boolean containsKey(K key) {
        return locate(Objects.requireNonNull(key)) >= 0;
    }

    /** Deletes a key without breaking probe chains. */
    public boolean remove(K key) {
        int i = locate(Objects.requireNonNull(key));
        if (i < 0) {
            return false;
        }
        keys[i] = DELETED;
        values[i] = null;
        size--;
        return true;
    }

    /** Returns the number of live keys. */
    public int size() {
        return size;
    }

    /** Returns the number of slots. */
    public int capacity() {
        return keys.length;
    }

    private int index(Object key) {
        // Widen before abs to handle Integer.MIN_VALUE without overflow.
        return (int) (Math.abs((long) key.hashCode()) % capacity());
    }

    private int locate(Object key) {
        int i = index(key);
        for (int step = 0; step < capacity(); step++) {
            Object current = keys[i];
            if (current == null) {
                return -1;
            }
            if (current != DELETED && current.equals(key)) {
                return i;
            }
            i = (i + 1) % capacity();
        }
        return -1;
    }

    private void insert(Object key, Object value) {
        int i = index(key);
        while (keys[i] != null && keys[i] != DELETED) {
            i = (i + 1) % capacity();
        }
        if (keys[i] == null) {
            occupied++;
        }
        keys[i] = key;
        values[i] = value;
        size++;
    }

    private void resize(int capacity) {
        Object[] oldKeys = keys;
        Object[] oldValues = values;
        keys = new Object[capacity];
        values = new Object[capacity];
        size = 0;
        occupied = 0;
        for (int i = 0; i < oldKeys.length; i++) {
            if (oldKeys[i] != null && oldKeys[i] != DELETED) {
                insert(oldKeys[i], oldValues[i]);
            }
        }
    }
}
