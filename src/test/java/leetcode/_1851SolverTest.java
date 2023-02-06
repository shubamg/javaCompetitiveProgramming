package leetcode;


import com.google.common.collect.Lists;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static leetcode._1851Solver.MIN_LENGTH_OUTSIDE_ANY_INTERVAL;
import static leetcode._1851Solver.Type.END;
import static leetcode._1851Solver.Type.START;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
public class _1851SolverTest {

    private _1851Solver solver;

    @Before
    public void setup() {
        solver = new _1851Solver();
    }

    @Test
    public void noIntervals() {
        solver.preProcess();

        final long someLocation = 1L;
        assertNoIntervalContains(someLocation);
    }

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
        final long intervalLocation = 2L;
        final _1851Solver.Interval
                pointInterval = _1851Solver.createIntervalBothInclusive(intervalLocation, intervalLocation);

        solver.addInterval(pointInterval);
        solver.preProcess();

        assertSizeOfEnclosingInterval(intervalLocation, pointInterval.getLength());
        final long locationBeforeInterval = intervalLocation - 1L;
        assertNoIntervalContains(locationBeforeInterval);
        assertNoIntervalContains(_1851Solver.getExclusiveEnd(intervalLocation));
    }

    @Test
    public void testDisjointIntervals() {
        final _1851Solver.Interval interval1 = _1851Solver.createIntervalBothInclusive(2L, 4L);
        final _1851Solver.Interval interval2 = _1851Solver.createIntervalBothInclusive(6L, 9L);

        solver.addInterval(interval1);
        solver.addInterval(interval2);
        solver.preProcess();

        final long locationInInterval1 = 4L;
        assertSizeOfEnclosingInterval(locationInInterval1, interval1.getLength());
        final long locationWithoutInterval = 5L;
        assertNoIntervalContains(locationWithoutInterval);
        final long locationInInterval2 = 6L;
        assertSizeOfEnclosingInterval(locationInInterval2, interval2.getLength());
    }

    @Test
    public void testTouchingIntervals() {
        final long endInclFirstInterval = 4L;
        final _1851Solver.Interval
                interval1 = _1851Solver.createIntervalBothInclusive(2L, endInclFirstInterval);
        final long boundaryLocation = _1851Solver.getExclusiveEnd(endInclFirstInterval);
        final _1851Solver.Interval
                interval2 = _1851Solver.createIntervalBothInclusive(boundaryLocation, 15L);

        solver.addInterval(interval1);
        solver.addInterval(interval2);
        solver.preProcess();

        final long lengthOfInterval2 = interval2.getLength();
        assertSizeOfEnclosingInterval(boundaryLocation, lengthOfInterval2);
    }

    @Test
    public void intersectingIntervals() {
        final _1851Solver.Interval longerInterval = _1851Solver.createIntervalBothInclusive(2L, 4L);
        final _1851Solver.Interval shorterInterval = _1851Solver.createIntervalBothInclusive(3L, 3L);

        solver.addInterval(longerInterval);
        solver.addInterval(shorterInterval);
        solver.preProcess();

        final long locationInBothIntervals = 3L;
        final long locationOnlyInLongInterval = 4L;

        assertSizeOfEnclosingInterval(locationInBothIntervals, shorterInterval.getLength());
        assertSizeOfEnclosingInterval(locationOnlyInLongInterval, longerInterval.getLength());
    }

    private void assertNoIntervalContains(final long locationWithoutInterval) {
        assertSizeOfEnclosingInterval(locationWithoutInterval, MIN_LENGTH_OUTSIDE_ANY_INTERVAL);
    }

    private void assertSizeOfEnclosingInterval(final long location, final long expectedLength) {
        Assert.assertEquals(expectedLength, solver.getSizeOfSmallestIntervalContaining(location));
    }
}
