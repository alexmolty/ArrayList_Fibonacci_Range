package telran.Range.iterators;

import telran.Range.Range;

import java.util.Iterator;

public class RangeBasicIterator implements Iterator<Integer> {
    int current;
    Range range;
    public RangeBasicIterator(Range range) {
        this.range = range;
        this.current = range.getMin();
    }

    @Override
    public boolean hasNext() {
        return current <= range.getMax();
    }

    @Override
    public Integer next() {
        return current++;
    }
}
