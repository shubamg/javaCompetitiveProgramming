package leetcode;


import org.junit.Assert;
import org.junit.Test;

import java.util.List;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
public class _1851SolverTest {

    @Test
    public void checkIntervalAddition() {
        final _1851Solver solver = new _1851Solver(1);
        solver.addInterval(2L, 3L);
        final List<_1851Solver.Point> points = solver.getPoints();
        Assert.assertEquals(2, points.size());

        final _1851Solver.Point startPoint = points.get(0);
        Assert.assertEquals(new _1851Solver.Point(2L), startPoint);

        final _1851Solver.Point endPoint = points.get(1);
        Assert.assertEquals(new _1851Solver.Point(3L), endPoint);
    }

    @Test
    public void testSmallestInterval() {
        final _1851Solver solver = new _1851Solver(1);
        final long locationInsideInterval = 2L;
        solver.addInterval(locationInsideInterval, locationInsideInterval);
        Assert.assertEquals(1L, solver.getSizeOfSmallestIntervalContaining(locationInsideInterval));
        final long locationBeforeInterval = 1L;
        Assert.assertEquals(-1L, solver.getSizeOfSmallestIntervalContaining(locationBeforeInterval));
    }

}