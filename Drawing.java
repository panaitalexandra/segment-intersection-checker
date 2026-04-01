import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Drawing extends JPanel {
    private List<Segment> segmente = new ArrayList<>();
    private List<Point> intersectii = new ArrayList<>();
    private Point punctStart = null, punctCurent = null;
    private int segmentCounter = 1;
    private Consumer<String> logger;

    public Drawing(Consumer<String> logger) {
        this.logger = logger;
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                punctStart = new Point(e.getX(), e.getY());
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                if (punctStart != null) {
                    Point punctEnd = new Point(e.getX(), e.getY());
                    Segment s = new Segment(punctStart, punctEnd, segmentCounter++);
                    segmente.add(s);
                    logger.accept("> Added Segment " + s.toString() + ".");
                    punctStart = null;
                    repaint();
                }
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                punctCurent = new Point(e.getX(), e.getY());
                repaint();
            }
        });
    }

    public void gasesteIntersectii() {
        intersectii.clear();
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < segmente.size(); i++) {
            for (int j = i + 1; j < segmente.size(); j++) {
                Point p = Algorithm.calculeazaIntersectie(segmente.get(i), segmente.get(j));
                if (p != null) intersectii.add(p);
            }
        }
        long endTime = System.currentTimeMillis();
        logger.accept("> Found " + intersectii.size() + " intersections.");
        repaint();
    }

    public void reset() {
        segmente.clear();
        intersectii.clear();
        segmentCounter = 1;
        logger.accept("> Canvas cleared.");
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Grid discret
        g2.setColor(new Color(240, 240, 245));
        for(int i=0; i<getWidth(); i+=40) g2.drawLine(i, 0, i, getHeight());
        for(int i=0; i<getHeight(); i+=40) g2.drawLine(0, i, getWidth(), i);

        // Segmente
        for (Segment s : segmente) {
            g2.setColor(new Color(240, 240, 245));
            g2.setColor(new Color(150, 180, 255));
            g2.drawLine((int)s.p1.x, (int)s.p1.y, (int)s.p2.x, (int)s.p2.y);
            g2.fillOval((int)s.p1.x-3, (int)s.p1.y-3, 6, 6);
            g2.fillOval((int)s.p2.x-3, (int)s.p2.y-3, 6, 6);
            g2.setColor(Color.GRAY);
            g2.drawString(s.toString(), (int)s.p1.x + 5, (int)s.p1.y - 5);
        }

        // Preview în timp ce desenezi
        if (punctStart != null && punctCurent != null) {
            g2.setColor(new Color(196, 134, 228, 255));
            g2.drawLine((int)punctStart.x, (int)punctStart.y, (int)punctCurent.x, (int)punctCurent.y);
        }

        // Intersecții (Cerculețe albe cu contur roșu)
        for (Point p : intersectii) {
            g2.setColor(Color.WHITE);
            g2.fillOval((int)p.x-4, (int)p.y-4, 8, 8);
            g2.setColor(Color.RED);
            g2.drawOval((int)p.x-6, (int)p.y-6, 12, 12);
        }
    }
}