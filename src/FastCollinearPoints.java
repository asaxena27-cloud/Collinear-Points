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

            // Copy all points except p so p isn't compared against itself
            Point[] others = new Point[n - 1];
            int idx = 0;
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    others[idx++] = naturalOrder[j];
                }
            }

            Arrays.sort(others, p.slopeOrder());

            int start = 0;
            while (start < others.length) {
                double targetSlope = p.slopeTo(others[start]);
                Point min = p;
                Point max = p;

                if (others[start].compareTo(min) < 0) min = others[start];
                if (others[start].compareTo(max) > 0) max = others[start];

                int end = start + 1;
                while (end < others.length && Double.compare(p.slopeTo(others[end]), targetSlope) == 0) {
                    if (others[end].compareTo(min) < 0) min = others[end];
                    if (others[end].compareTo(max) > 0) max = others[end];
                    end++;
                }

                // 3 other points + p = 4 collinear points; only add when p is the minimum endpoint
                if (end - start >= 3 && p.compareTo(min) == 0) {
                    segmentsList.add(new LineSegment(min, max));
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
