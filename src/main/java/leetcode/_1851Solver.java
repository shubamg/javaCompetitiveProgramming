package leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
// 1851. Minimum Interval to Include Each Query
public class _1851Solver {

    private static final long MIN_LOCATION = 1L;
    private static final long MIN_LENGTH_OUTSIDE_ANY_INTERVAL = -1L;
    private final List<Point> points;
    private final SortedMap<Long, Set<Point>> locationToPoints;
    private final PriorityQueue<Long> lengths;
    private final List<Result> sortedResults;


    _1851Solver(final int numIntervals) {
        points = new ArrayList<>(2 * numIntervals);
        locationToPoints = new TreeMap<>();
        lengths = new PriorityQueue<>();
        sortedResults = new ArrayList<>();
    }

    void addInterval(final long startIncl, final long endIncl) {
        final long length = getLength(startIncl, endIncl);
        final Point startPoint = new Point(startIncl, length, Type.START);
        addPoint(startPoint);
        final Point endPoint = new Point(endIncl + 1L, length, Type.END);
        addPoint(endPoint);
    }

    private void addPoint(final Point point) {
        locationToPoints.computeIfAbsent(point.getLocation(), k -> new HashSet<>()).add(point);
        points.add(point);
    }

    static long getLength(final long startIncl, final long endIncl) {
        return endIncl - startIncl + 1L;
    }

    List<Point> getPoints() {
        return points;
    }

    void preProcess() {
        sortedResults.add(new Result(MIN_LENGTH_OUTSIDE_ANY_INTERVAL, MIN_LOCATION));
        locationToPoints.forEach(this::processLocation);
    }

    private void processLocation(final long location, final Set<Point> points) {
        points.forEach(this::processPoint);
        final long minLengthAtLocation = lengths.isEmpty() ? MIN_LENGTH_OUTSIDE_ANY_INTERVAL : -lengths.peek();
        sortedResults.add(new Result(minLengthAtLocation, location));
    }

    private void processPoint(final Point point) {
        final long negativeLength = -point.getLength();
        if (point.getType() == Type.START) {
            lengths.add(negativeLength);
        } else {
            lengths.remove(negativeLength);
        }
    }


    long getSizeOfSmallestIntervalContaining(final long location) {
        final long someLength = 0L;
        final int floorIndex = getFloorIndex(new Result(someLength, location));
        return sortedResults.get(floorIndex).getMinLength();
    }

    private int getFloorIndex(final Result key) {
        final int index = Collections.binarySearch(sortedResults, key);
        final boolean keyExists = index >= 0;
        if (keyExists) {
            return index;
        }
        final int insertionPoint = -(index + 1);
        return insertionPoint - 1;
    }

    static class Point implements Comparable<Point> {
        private final long location;
        private final long length;
        private final Type type;

        Point(final long location, final long length, final Type type) {
            this.location = location;
            this.length = length;
            this.type = type;
        }

        private long getLocation() {
            return location;
        }

        private long getLength() {
            return length;
        }

        private Type getType() {
            return type;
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
            if (length != point.length) {
                return false;
            }
            return type == point.type;
        }

        @Override
        public int hashCode() {
            int result = (int) (location ^ (location >>> 32));
            result = 31 * result + (int) (length ^ (length >>> 32));
            result = 31 * result + (type != null ? type.hashCode() : 0);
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
                    ", type=" + type +
                    '}';
        }
    }

    enum Type {
        START,
        END;
    }

    static class Result implements Comparable<Result> {
        private final long minLength;
        private final long location;

        private Result(final long minLength, final long location) {
            this.minLength = minLength;
            this.location = location;
        }

        private long getMinLength() {
            return minLength;
        }

        private long getLocation() {
            return location;
        }

        @Override
        public String toString() {
            return "Result{" +
                    "minLength=" + minLength +
                    ", location=" + location +
                    '}';
        }


        @Override
        public int compareTo(final Result that) {
            return Comparator.comparingLong(Result::getLocation).compare(this, that);
        }
    }
}
