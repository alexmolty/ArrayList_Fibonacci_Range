package telran.Range.iterators;

import telran.Range.Range;

import java.util.Iterator;

public class RangeReverseIterator implements Iterator<Integer> {
    int current;
    Range range;
    public RangeReverseIterator(Range range) {
        this.range = range;
        this.current = this.range.getMax();
    }

    @Override
    public boolean hasNext() {
        return current >= range.getMin();
    }

    @Override
    public Integer next() {
        return current--;
    }
}
