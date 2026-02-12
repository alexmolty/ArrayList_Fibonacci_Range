package telran.Fibonacci;

import java.util.Iterator;

public class Fibonacci implements Iterable<Integer> {
    private int quantity;

    public Fibonacci(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (quantity >= 48) {
            throw new IllegalArgumentException("Quantity must be less than 48, because of integer overflow");
        }
        this.quantity = quantity;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int counter = 0;
            private int prev = 0;
            private int curr = 1;
            @Override
            public boolean hasNext() {
                return counter < quantity;
            }

            @Override
            public Integer next() {
                int res = prev;
                int next = prev + curr;
                prev = curr;
                curr = next;
                counter++;
                return res;
            }
        };
    }
}
