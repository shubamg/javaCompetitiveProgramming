package leetcode;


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
        final _1851Solver solver = new _1851Solver(1);
        final long startIncl = 2L;
        final long endIncl = 4L;
        solver.addInterval(startIncl, endIncl);
        final long length = _1851Solver.getLength(startIncl, endIncl);

        final List<_1851Solver.Point> points = solver.getPoints();
        Assert.assertEquals(2, points.size());

        final _1851Solver.Point startPoint = points.get(0);
        Assert.assertEquals(new _1851Solver.Point(startIncl, length, START), startPoint);

        final _1851Solver.Point endPoint = points.get(1);
        final long endExcl = endIncl + 1L;
        Assert.assertEquals(new _1851Solver.Point(endExcl, length, END), endPoint);
    }

    @Test
    public void testSmallestInterval() {
        final _1851Solver solver = new _1851Solver(1);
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
        final _1851Solver solver = new _1851Solver(2);
        solver.addInterval(2L, 4L);
        solver.addInterval(6L, 9L);
        solver.preProcess();
        Assert.assertEquals(3L, solver.getSizeOfSmallestIntervalContaining(4L));
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(5L));
        Assert.assertEquals(4L, solver.getSizeOfSmallestIntervalContaining(6L));
    }
}
