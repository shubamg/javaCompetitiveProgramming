package leetcode;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Created by Shubham Gupta
 * on 03 Feb 2023.
 */
// 1851. Minimum Interval to Include Each Query
public class _1851Solver {

    private static final long MIN_LOCATION = 1L;
    static final long MIN_LENGTH_OUTSIDE_ANY_INTERVAL = -1L;
    private final SortedMap<Long, Set<Point>> locationToPoints;
    private final PriorityQueue<Long> lengths;
    private final NavigableMap<Long, Long> locationToMinLengthMap;
    private final List<MinLengthAtLocation> locationToMinLength;

    _1851Solver() {
        locationToPoints = new TreeMap<>();
        lengths = new PriorityQueue<>();
        locationToMinLengthMap = new TreeMap<>();
        locationToMinLength = new ArrayList<>();
    }

    static Interval createIntervalBothInclusive(final long startIncl, final long endIncl) {
        final long endExclusive = getExclusiveEnd(endIncl);
        return new Interval(startIncl, endExclusive);
    }

    static long getExclusiveEnd(final long endIncl) {
        return endIncl + 1L;
    }

    void addInterval(final Interval interval) {
        addPoint(interval.getStartPoint());
        addPoint(interval.getEndPoint());
    }

    List<Point> getPoints() {
        return locationToPoints.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
    }

    void preProcess() {
        final long locationBeforeMinLocation = MIN_LOCATION - 1L;
        putLocationAndMinLength(locationBeforeMinLocation, MIN_LENGTH_OUTSIDE_ANY_INTERVAL);
        locationToPoints.forEach(this::processLocation);
    }

    long getSizeOfSmallestIntervalContaining(final long location) {
        return locationToMinLengthMap.floorEntry(location).getValue();
        final int floorIndex = getFloorIndex(locationToMinLength, location);
    }

    private void addPoint(final Point point) {
        locationToPoints.computeIfAbsent(point.getLocation(), k -> new HashSet<>()).add(point);
    }

    private void processLocation(final long location, final Set<Point> points) {
        points.forEach(this::processPoint);
        final long minLengthAtLocation = lengths.isEmpty() ? MIN_LENGTH_OUTSIDE_ANY_INTERVAL : lengths.peek();
        putLocationAndMinLength(location, minLengthAtLocation);
    }

    private void putLocationAndMinLength(final long location, final long minLengthAtLocation) {
        locationToMinLengthMap.put(location, minLengthAtLocation);
        locationToMinLength.add(new MinLengthAtLocation(location, minLengthAtLocation));
    }

    static <T> int getFloorIndex(final List<? extends Comparable<? super T>> list, final T key) {
        final int binSearchResult = Collections.binarySearch(list, key);
        if (binSearchResult >= 0) {
            return binSearchResult;
        }
        final int higherIndex = -binSearchResult - 1;
        return higherIndex - 1;
    }

    private void processPoint(final Point point) {
        final long intervalLength = point.getLength();
        if (point.getType() == Type.START) {
            lengths.add(intervalLength);
        } else {
            lengths.remove(intervalLength);
        }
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

    static class Interval {
        private final long startInclusive;
        private final long endExclusive;
        private final long length;

        Interval(final long startInclusive, final long endExclusive) {
            this.startInclusive = startInclusive;
            this.endExclusive = endExclusive;
            this.length = calculateLength(startInclusive, endExclusive);
        }

        private long calculateLength(final long startInclusive, final long endExclusive) {
            return endExclusive - startInclusive;
        }

        Point getStartPoint() {
            return new Point(startInclusive, length, Type.START);
        }

        Point getEndPoint() {
            return new Point(endExclusive, length, Type.END);
        }

        long getLength() {
            return this.length;
        }

        @Override
        public String toString() {
            return "Interval{" +
                    "startInclusive=" + startInclusive +
                    ", endExclusive=" + endExclusive +
                    ", length=" + length +
                    '}';
        }
    }

    enum Type {
        START,
        END
    }

    private static class MinLengthAtLocation implements Comparable<MinLengthAtLocation> {
        private final long location;
        private final long minIntervalLength;

        private MinLengthAtLocation(final long location, final long minIntervalLength) {
            this.location = location;
            this.minIntervalLength = minIntervalLength;
        }

        @Override
        public String toString() {
            return "MinLengthAtLocation{" +
                    "location=" + location +
                    ", minIntervalLength=" + minIntervalLength +
                    '}';
        }

        @Override
        public int compareTo(final MinLengthAtLocation that) {
            return Comparator.<MinLengthAtLocation>comparingLong(p -> p.location).compare(this, that);
        }
    }
}
