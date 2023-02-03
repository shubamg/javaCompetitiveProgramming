package leetcode;


import org.junit.Assert;
import org.junit.Test;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
public class _1851SolverTest {

    @Test
    public void checkIntervalAddition() {
        final _1851Solver solver = new _1851Solver();
        solver.addInterval(2L, 3L);
        Assert.assertEquals(2, solver.getPoints().size());
    }

}