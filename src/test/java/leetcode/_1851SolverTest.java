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
    public void checkIntervalAddition() {
        final _1851Solver solver = new _1851Solver();
        final long startIncl = 2L;
        final long endIncl = 4L;
        solver.addInterval(startIncl, endIncl);

        final List<_1851Solver.Point> points = solver.getPoints();

        final long length = _1851Solver.getLength(startIncl, endIncl);
        final long endExcl = endIncl + 1L;
        final _1851Solver.Point startPoint = new _1851Solver.Point(startIncl, length, START);
        final _1851Solver.Point endPoint = new _1851Solver.Point(endExcl, length, END);
        final List<_1851Solver.Point> expectedPoints = Lists.newArrayList(startPoint, endPoint);
        Assert.assertEquals(expectedPoints, points);
    }

    @Test
    public void testSmallestInterval() {
        final _1851Solver solver = new _1851Solver();
        final long locationInsideInterval = 2L;
        solver.addInterval(locationInsideInterval, locationInsideInterval);
        solver.preProcess();
        Assert.assertEquals(1L, solver.getSizeOfSmallestIntervalContaining(locationInsideInterval));
        final long locationBeforeInterval = 1L;
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(locationBeforeInterval));
    }

    @Test
    public void lengthCalculation() {
        Assert.assertEquals(1L, _1851Solver.getLength(1L, 1L));
        Assert.assertEquals(2L, _1851Solver.getLength(1L, 2L));
    }

    @Test
    public void test2Intervals() {
        final _1851Solver solver = new _1851Solver();
        solver.addInterval(2L, 4L);
        solver.addInterval(6L, 9L);
        solver.preProcess();
        Assert.assertEquals(3L, solver.getSizeOfSmallestIntervalContaining(4L));
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(5L));
        Assert.assertEquals(4L, solver.getSizeOfSmallestIntervalContaining(6L));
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
}
