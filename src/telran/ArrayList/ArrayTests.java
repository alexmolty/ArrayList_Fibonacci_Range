package telran.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ArrayTests {
    List<Integer> list = new ArrayList<>();
    Integer[] numbersArray = {-2, 7, -3, 6, 8, 4, 160, 17, 2000, -2, 0, -245};

    @BeforeEach
    void setUp() throws Exception {
        for (Integer integer : numbersArray) {
            list.add(integer);
        }
    }

    @Test
    void testAdd() {
        assertEquals(list.size(), numbersArray.length);
        assertTrue(list.add(10000));
        assertEquals(list.size(), numbersArray.length + 1);
        assertTrue(list.contains(10000));
        assertTrue(list.add(null));
        assertTrue(list.contains(null));
        list.add(2, 400);
        assertTrue(list.contains(400));
        assertEquals(400, list.get(2));

        list.clear();
        for (int i = 0; i < 50000; i++) {
            list.add(i, Integer.valueOf(i));
        }
        assertEquals(50000, list.size());
        assertEquals(0, list.get(0));
        assertEquals(34567, list.get(34567));

        assertThrows(IndexOutOfBoundsException.class, () -> list.add(50001, 100000));
    }

    @Test
    void testRemove() {
        assertTrue(list.contains(160));
        list.remove((Integer) 160);
        assertFalse(list.contains(160));

        assertTrue(list.contains(-2));
        list.remove(Integer.valueOf(-2));
        assertFalse(list.contains(-20));

        assertTrue(list.contains(7));
        ((Collection<Integer>) list).remove(7);
        assertFalse(list.contains(7));

        list.clear();
        for (int i = 0; i < 50000; i++) {
            list.add(i, i);
        }
        list.remove(23456);
        assertEquals(49999, list.size());
        assertFalse(list.contains(23456));

        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(50001));
    }

    //{-2, 7, -3, 6, 8, 4, 160, 17, 2000, -2, 0, -245}
    @Test
    void testGet() {
        assertEquals(-2, list.get(0));
        assertEquals(160, list.get(6));
        assertEquals(-245, list.get(list.size() - 1));
        assertEquals(-2, list.getFirst());
        assertEquals(-245, list.getLast());
        list.set(0, null);
        assertNull(list.get(0));

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(15));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        list.clear();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));

    }

    @Test
    void testSet() {
        list.set(0, 1000);
        assertEquals(1000, list.get(0));
        list.set(1, Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, list.get(1));
        list.set(2, Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, list.get(2));
        list.set(3, null);
        assertNull(list.get(3));

        assertThrows(IndexOutOfBoundsException.class, () -> list.set(list.size() + 1, 5000));
    }

    @Test
    void testClear() {
        assertEquals(numbersArray.length, list.size());
        assertTrue(list.contains(160));
        list.clear();
        assertEquals(0, list.size());
        assertFalse(list.contains(160));

        list.add(null);
        assertEquals(1, list.size());
        assertTrue(list.contains(null));
        list.clear();
        list.clear();
        assertEquals(0, list.size());
        assertFalse(list.contains(null));
    }

    //{-2, 7, -3, 6, 8, 4, 160, 17, 2000, -2, 0, -245}
    @Test
    void testSortAscending() {
        Comparator<Integer> comparator = new Comparator<>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        };
        list.sort(comparator);
        assertArrayEquals(new Integer[]{-245, -3, -2, -2, 0, 4, 6, 7, 8, 17, 160, 2000}, list.toArray());
    }

    @Test
    void testSortDescending() {
        Comparator<Integer> comparator = new Comparator<>() {
            @Override
            public int compare(Integer a, Integer b) {
                return b.compareTo(a);
            }
        };
        list.sort(comparator);
        assertArrayEquals(new Integer[]{2000, 160, 17, 8, 7, 6, 4, 0, -2, -2, -3, -245}, list.toArray());
    }

    @Test
    void testSortWithNulls() {
        Comparator<Integer> comparator = new Comparator<>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        };
        list.add(null);
        assertThrows(NullPointerException.class, () -> list.sort(comparator));
    }
    @Test
    void testSortEmptyList() {
        Comparator<Integer> comparator = new Comparator<>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a.compareTo(b);
            }
        };
        list.clear();
        assertArrayEquals(new Integer[]{}, list.toArray());
        list.sort(comparator);
        assertArrayEquals(new Integer[]{}, list.toArray());
    }

    //{-2, 7, -3, 6, 8, 4, 160, 17, 2000, -2, 0, -245}
    @Test
    void testIndexOf() {
        assertEquals(0, list.indexOf(-2));
        assertEquals(6,list.indexOf(160));
        assertEquals(-1,list.indexOf(null));
        list.clear();
        assertEquals(-1,list.indexOf(160));

        list.add(123);
        list.add(null);
        list.add(null);
        assertEquals(1,list.indexOf(null));

    }

    //{-2, 7, -3, 6, 8, 4, 160, 17, 2000, -2, 0, -245}
    @Test
    void testLastIndexOf() {
        assertEquals(9, list.lastIndexOf(-2));
        assertEquals(6, list.lastIndexOf(160));
        assertEquals(-1, list.lastIndexOf(null));
        list.clear();
        assertEquals(-1, list.lastIndexOf(160));

        list.add(123);
        list.add(null);
        list.add(null);
        assertEquals(2,list.lastIndexOf(null));
    }
}