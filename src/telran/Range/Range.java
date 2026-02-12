package telran.Range;

import telran.Range.iterators.*;

import java.util.Iterator;

public class Range implements Iterable<Integer>{
    int min;
    int max;
    public int iteratorStatus;

    public Range(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public int getMin() {
        return min;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    @Override
    public Iterator<Integer> iterator() {
        return switch (iteratorStatus) {
            case 1 -> new telran.Range.iterators.RangeReverseIterator(this);
            case 2 -> new RangeEvenPositiveIterator(this);
            default -> new RangeBasicIterator(this);
        };
    }
}
