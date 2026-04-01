public class Algorithm {
    public static Point calculeazaIntersectie(Segment s1, Segment s2) {
        // Formulele din cursul tău
        double a1 = s1.p1.y - s1.p2.y;
        double b1 = s1.p2.x - s1.p1.x;
        double c1 = s1.p1.x * s1.p2.y - s1.p2.x * s1.p1.y;

        double a2 = s2.p1.y - s2.p2.y;
        double b2 = s2.p2.x - s2.p1.x;
        double c2 = s2.p1.x * s2.p2.y - s2.p2.x * s2.p1.y;

        double det = a1 * b2 - a2 * b1;

        if (Math.abs(det) < 1e-9) return null; // Segmente paralele

        double x = (b1 * c2 - b2 * c1) / det;
        double y = (a2 * c1 - a1 * c2) / det;

        Point p = new Point(x, y);

        // Verificăm dacă punctul se află pe ambele segmente
        if (estePeSegment(s1, p) && estePeSegment(s2, p)) {
            return p;
        }
        return null;
    }

    private static boolean estePeSegment(Segment s, Point p) {
        return Math.min(s.p1.x, s.p2.x) - 0.1 <= p.x && p.x <= Math.max(s.p1.x, s.p2.x) + 0.1 &&
                Math.min(s.p1.y, s.p2.y) - 0.1 <= p.y && p.y <= Math.max(s.p1.y, s.p2.y) + 0.1;
    }
}