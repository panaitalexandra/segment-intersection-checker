public class Point implements Comparable<Point> {
    public double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int compareTo(Point o) {
        if (Math.abs(this.x - o.x) > 1e-9) {
            return Double.compare(this.x, o.x);
        }
        return Double.compare(this.y, o.y);
    }

    @Override
    public String toString() {
        return "(" + String.format("%.2f", x) + ", " + String.format("%.2f", y) + ")";
    }
}