package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
// 1851. Minimum Interval to Include Each Query
public class _1851Solver {

    private final List<Point> points;

    _1851Solver(final int numIntervals) {
        points = new ArrayList<>(2 * numIntervals);
    }

    void addInterval(final long startIncl, final long endIncl) {
        points.add(new Point(startIncl));
        points.add(new Point(endIncl));
    }

    public List<Point> getPoints() {
        return points;
    }


    static class Point {
        private final long location;

        Point(final long location) {
            this.location = location;
        }

        long getLocation() {
            return location;
        }
    }
}
