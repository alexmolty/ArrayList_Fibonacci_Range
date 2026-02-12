package telran.Range.iterators.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import telran.Range.Range;

import static org.junit.jupiter.api.Assertions.*;

class RangeTest {
    int[] expected = {1,2,3,4,5,6,7};
    Range range = new Range(1,7);

    @BeforeEach
    void setUp() throws Exception {
        range = new Range(1,7);
    }

    @Test
    void testBasicIterator() {
        int index = 0;
        for (int elementRange : range) {
            assertEquals(expected[index++], elementRange);
        }
        assertEquals(expected.length, index);
    }
    @Test
    void testReverseIterator(){
        int index = expected.length-1;
        range.iteratorStatus = 1;
        for (int elementRange : range) {
            assertEquals(expected[index--], elementRange);
        }
        assertEquals(-1, index);
    }
    @Test
    void testEvenPositiveIterator(){
        Range range = new Range(-100, 10);
        int[] expected = {0,2,4,6,8,10};
        range.iteratorStatus = 2;
        int index = 0;
        for (int elementRange : range) {
            assertEquals(expected[index++], elementRange);
        }
        assertEquals(expected.length, index);
    }
    @Test
    void testPosEvenIteratorAllNegative(){
        Range range = new Range(-100, -10);
        range.iteratorStatus = 2;
        int index = 0;
        for (int elementRange : range) {
            index++;
        }
        assertEquals(0, index);
    }
}