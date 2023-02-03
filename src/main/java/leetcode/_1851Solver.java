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

    long getSizeOfSmallestIntervalContaining(final long location) {
        final Point startPoint = points.get(0);
        final Point endPoint = points.get(1);
        if (location < startPoint.location || endPoint.location < location) {
            return -1L;
        }
        return 1L;
    }


    static class Point {
        private final long location;

        Point(final long location) {
            this.location = location;
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }

            final Point point = (Point) o;

            return location == point.location;
        }

        @Override
        public int hashCode() {
            return (int) (location ^ (location >>> 32));
        }
    }
}
