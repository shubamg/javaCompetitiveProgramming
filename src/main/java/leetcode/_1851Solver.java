package leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        final long length = getLength(startIncl, endIncl);
        points.add(new Point(startIncl, length));
        points.add(new Point(endIncl + 1L, length));
    }

    static long getLength(final long startIncl, final long endIncl) {
        return endIncl - startIncl + 1L;
    }

    public List<Point> getPoints() {
        return points;
    }

    long getSizeOfSmallestIntervalContaining(final long location) {
        sortPoints();
        final Map<Long, Integer> lengthToCount = new HashMap<>();
        for (final Point point : points) {
//            point.getLength()
        }
        final Point startPoint = points.get(0);
        final Point endPoint = points.get(1);
        if (location < startPoint.location || endPoint.location < location) {
            return -1L;
        }
        return 1L;
    }

    void sortPoints() {
        Collections.sort(points);
    }


    static class Point implements Comparable<Point> {
        private final long location;
        private final long length;

        Point(final long location, final long length) {
            this.location = location;
            this.length = length;
        }

        long getLocation() {
            return location;
        }

        long getLength() {
            return length;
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

            if (location != point.location) {
                return false;
            }
            return length == point.length;
        }

        @Override
        public int hashCode() {
            int result = (int) (location ^ (location >>> 32));
            result = 31 * result + (int) (length ^ (length >>> 32));
            return result;
        }

        @Override
        public int compareTo(final Point that) {
            return Comparator.comparingLong(Point::getLocation).compare(this, that);
        }

        @Override
        public String toString() {
            return "Point{" +
                    "location=" + location +
                    ", length=" + length +
                    '}';
        }
    }
}
