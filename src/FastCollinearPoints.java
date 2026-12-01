import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FastCollinearPoints {

    private final LineSegment[] foundSegments;

    /**
     * Finds all maximal line segments containing 4 or more points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public FastCollinearPoints(Point[] points) {
        if (points == null) {
            throw new IllegalArgumentException("points array cannot be null");
        }
        for (Point point : points) {
            if (point == null) {
                throw new IllegalArgumentException("points array cannot contain null");
            }
        }

        Point[] naturalOrder = Arrays.copyOf(points, points.length);
        Arrays.sort(naturalOrder);

        for (int i = 1; i < naturalOrder.length; i++) {
            if (naturalOrder[i].compareTo(naturalOrder[i - 1]) == 0) {
                throw new IllegalArgumentException("points array cannot contain repeated points");
            }
        }

        List<LineSegment> segmentsList = new ArrayList<>();
        int n = naturalOrder.length;

        for (int i = 0; i < n; i++) {
            Point p = naturalOrder[i];
            Point[] bySlope = Arrays.copyOf(naturalOrder, n);
            Arrays.sort(bySlope, p.slopeOrder());

            int start = 1;
            while (start < n) {
                double targetSlope = p.slopeTo(bySlope[start]);
                int end = start + 1;
                while (end < n && Double.compare(p.slopeTo(bySlope[end]), targetSlope) == 0) {
                    end++;
                }

                int runLength = end - start;
                if (runLength >= 3 && p.compareTo(bySlope[start]) < 0) {
                    segmentsList.add(new LineSegment(p, bySlope[end - 1]));
                }

                start = end;
            }
        }

        foundSegments = segmentsList.toArray(new LineSegment[0]);
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        return foundSegments.length;
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        return Arrays.copyOf(foundSegments, foundSegments.length);
    }
}
