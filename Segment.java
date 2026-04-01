public class Segment {
    public Point p1, p2;
    public int id;

    public Segment(Point p1, Point p2, int id) {
        if (p1.compareTo(p2) < 0) {
            this.p1 = p1;
            this.p2 = p2;
        } else {
            this.p1 = p2;
            this.p2 = p1;
        }
        this.id = id;
    }

    public double getYatX(double x) {
        if (Math.abs(p1.x - p2.x) < 1e-9) return p1.y;
        double m = (p2.y - p1.y) / (p2.x - p1.x);
        return p1.y + m * (x - p1.x);
    }

    @Override
    public String toString() {
        return "S" + id;
    }
}