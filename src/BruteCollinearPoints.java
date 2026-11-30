/******************************************************************************
 *  BruteCollinearPoints.java                         *** STUDENT FILE ***
 *
 *  Finds every line segment that connects exactly 4 points, by examining
 *  every combination of 4 points (brute force).
 *
 *  REQUIREMENTS
 *  - For each group of 4 collinear points p, q, r, s, check whether the
 *    slopes p->q, p->r, and p->s are all equal.
 *  - Include each line segment containing 4 points exactly once.
 *    If 4 points appear on a segment in the order p -> q -> r -> s, include
 *    either p -> s or s -> p (but not both), and do not include sub-segments
 *    such as p -> r or q -> r.
 *  - You may assume the input has NO 5 or more collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data: if the caller
 *    modifies the returned array, the next call to segments() must still
 *    return the correct segments.
 *
 *  PERFORMANCE
 *  - Time proportional to n^4 in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BruteCollinearPoints {

    private final LineSegment[] foundSegments;

    /**
     * Finds all line segments containing 4 points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public BruteCollinearPoints(Point[] points) {
        // Validate input array and elements before sorting to avoid NullPointerException
        if (points == null) {
            throw new IllegalArgumentException("points array cannot be null");
        }
        for (Point point : points) {
            if (point == null) {
                throw new IllegalArgumentException("points array cannot contain null");
            }
        }
        Point[] sortedPoints = Arrays.copyOf(points, points.length);
        Arrays.sort(sortedPoints);

        for (int i = 1; i < sortedPoints.length; i++) {
            if (sortedPoints[i].compareTo(sortedPoints[i - 1]) == 0) {
                throw new IllegalArgumentException("points array cannot contain repeated points");
            }
        }

        List<LineSegment> segmentsList = new ArrayList<>();
        int n = sortedPoints.length;

        for (int i = 0; i < n; i++) {
            Point p = sortedPoints[i];
            for (int j = i + 1; j < n; j++) {
                Point q = sortedPoints[j];
                double slopePQ = p.slopeTo(q);
                for (int k = j + 1; k < n; k++) {
                    Point r = sortedPoints[k];
                    double slopePR = p.slopeTo(r);
                    if (Double.compare(slopePQ, slopePR) != 0) {
                        continue;
                    }
                    for (int l = k + 1; l < n; l++) {
                        Point s = sortedPoints[l];
                        double slopePS = p.slopeTo(s);
                        if (Double.compare(slopePQ, slopePS) == 0) {
                            segmentsList.add(new LineSegment(p, sortedPoints[l]));
                        }
                    }
                }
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
