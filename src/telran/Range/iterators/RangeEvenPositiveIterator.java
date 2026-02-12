package telran.Range.iterators;

import telran.Range.Range;

import java.util.Iterator;

public class RangeEvenPositiveIterator implements Iterator<Integer> {
    int current;
    Range range;
    public RangeEvenPositiveIterator(Range range) {
        this.range = range;
        int start = Math.max(range.getMin(), 0);
        if(start % 2 != 0) start++;
        this.current = start;
    }

    @Override
    public boolean hasNext() {
        return current <= range.getMax();
    }

    @Override
    public Integer next() {
        int res = current;
        current += 2;
        return res;
    }
}
