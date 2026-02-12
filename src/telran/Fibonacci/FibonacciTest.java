package telran.Fibonacci;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciTest {
    Fibonacci fib0 = new Fibonacci(0);
    Fibonacci fib1 = new Fibonacci(1);
    Fibonacci fib5 = new Fibonacci(5);
    Fibonacci fib20 = new Fibonacci(20);
    Fibonacci fib47 = new Fibonacci(47);
    @Test
    void testNegativeQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new Fibonacci(-1));
    }

    @Test
    void testIterator0() {
        List<Integer> fibActual = new ArrayList<>();
        for (int n : fib0) {
            fibActual.add(n);
        }
        Integer[] fibExpected = {};
        assertArrayEquals(fibExpected, fibActual.toArray());
    }

    @Test
    void testIteratorArraylist1() {
        List<Integer> fibActual = new ArrayList<>();
        Integer[] fibExpected = {0};
        for (int n : fib1) {
            fibActual.add(n);
        }
        assertArrayEquals(fibExpected, fibActual.toArray());
    }

    @Test
    void testIteratorArraylist5() {
        List<Integer> fibActual = new ArrayList<>();
        Integer[] fibExpected = {0, 1, 1, 2, 3};
        for (int n : fib5) {
            fibActual.add(n);
        }
        assertArrayEquals(fibExpected, fibActual.toArray());
    }

    @Test
    void testIteratorArraylist20() {
        List<Integer> fibActual = new ArrayList<>();
        Integer[] fibExpected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181};
        for (int n : fib20) {
            fibActual.add(n);
        }
        assertArrayEquals(fibExpected, fibActual.toArray());
    }
    @Test
    void testIteratorArraylist47() {
        List<Integer> fibActual = new ArrayList<>();
        Integer[] fibExpected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903};
        for (int n : fib47) {
            fibActual.add(n);
        }
        assertArrayEquals(fibExpected, fibActual.toArray());
    }
    @Test
    void testIteratorArraylist48() {
        assertThrows(IllegalArgumentException.class,
                () -> new Fibonacci(48));
    }
}