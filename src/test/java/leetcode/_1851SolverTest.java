package leetcode;


import com.google.common.collect.Lists;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

import static leetcode._1851Solver.Type.END;
import static leetcode._1851Solver.Type.START;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
public class _1851SolverTest {

    @Test
    public void intervalLengthCalculation() {
        Assert.assertEquals(0L, new _1851Solver.Interval(1L, 1L).getLength());
        Assert.assertEquals(1L, new _1851Solver.Interval(1L, 2L).getLength());
        Assert.assertEquals(2L, new _1851Solver.Interval(1L, 3L).getLength());
    }

    @Test
    public void intervalCreation() {
        final long startInclusive = 2L;
        final long endExclusive = 3L;
        final _1851Solver.Interval interval = new _1851Solver.Interval(startInclusive, endExclusive);
        final long length = endExclusive - startInclusive;
        final _1851Solver.Point startPoint = new _1851Solver.Point(startInclusive, length, START);
        final _1851Solver.Point endPoint = new _1851Solver.Point(endExclusive, length, END);
        Assert.assertEquals(startPoint, interval.getStartPoint());
        Assert.assertEquals(endPoint, interval.getEndPoint());
        Assert.assertEquals(length, interval.getLength());
    }

    @Test
    public void checkIntervalAddition() {
        final _1851Solver solver = new _1851Solver();
        final long startIncl = 2L;
        final long endIncl = 4L;
        final _1851Solver.Interval interval = _1851Solver.createIntervalBothInclusive(startIncl, endIncl);

        solver.addInterval(interval);

        final List<_1851Solver.Point> points = solver.getPoints();
        final _1851Solver.Point startPoint = interval.getStartPoint();
        final _1851Solver.Point endPoint = interval.getEndPoint();
        final List<_1851Solver.Point> expectedPoints = Lists.newArrayList(startPoint, endPoint);
        Assert.assertEquals(expectedPoints, points);
    }

    @Test
    public void pointInterval() {
        final _1851Solver solver = new _1851Solver();
        final long intervalLocation = 2L;
        final _1851Solver.Interval
                pointInterval = _1851Solver.createIntervalBothInclusive(intervalLocation, intervalLocation);

        solver.addInterval(pointInterval);
        solver.preProcess();

        Assert.assertEquals(pointInterval.getLength(), solver.getSizeOfSmallestIntervalContaining(intervalLocation));
        final long locationBeforeInterval = intervalLocation - 1L;
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(locationBeforeInterval));
    }

    @Test
    public void testDisjointIntervals() {
        final _1851Solver solver = new _1851Solver();
        final _1851Solver.Interval interval1 = _1851Solver.createIntervalBothInclusive(2L, 4L);
        solver.addInterval(interval1);
        final _1851Solver.Interval interval = _1851Solver.createIntervalBothInclusive(6L, 9L);
        solver.addInterval(interval);
        solver.preProcess();
        Assert.assertEquals(3L, solver.getSizeOfSmallestIntervalContaining(4L));
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(5L));
        Assert.assertEquals(4L, solver.getSizeOfSmallestIntervalContaining(6L));
    }

    @Test
    public void testTouchingIntervals() {
        final _1851Solver solver = new _1851Solver();
        final long startOfFirstInterval = 2L;
        final long endInclFirstInterval = 4L;
        final _1851Solver.Interval
                interval1 = _1851Solver.createIntervalBothInclusive(startOfFirstInterval, endInclFirstInterval);
        solver.addInterval(interval1);
        final long startInclSecondInterval = endInclFirstInterval + 1L;
        final long endInclSecondInterval = 15L;
        final _1851Solver.Interval
                interval2 = _1851Solver.createIntervalBothInclusive(startInclSecondInterval, endInclSecondInterval);
        solver.addInterval(interval2);
        solver.preProcess();
        final long locationInFirstInterval = endInclFirstInterval;
        Assert.assertEquals(interval1.getLength(), solver.getSizeOfSmallestIntervalContaining(locationInFirstInterval));
        final long locationAtBoundary = startInclSecondInterval;
        Assert.assertEquals(interval2.getLength(), solver.getSizeOfSmallestIntervalContaining(locationAtBoundary));
        final long locationInSecondInterval = 6L;
        Assert.assertEquals(interval2.getLength(), solver.getSizeOfSmallestIntervalContaining(locationInSecondInterval));
    }
}
