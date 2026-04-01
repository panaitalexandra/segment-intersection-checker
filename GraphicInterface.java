import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class GraphicInterface extends JFrame {
    private JTextArea logArea;
    private static final Color COLOR_PASTEL_PINK = new Color(255, 230, 240);
    private static final Color COLOR_SOFT_PURPLE = new Color(230, 220, 255);
    private static final Color COLOR_ACCENT_ROSE = new Color(255, 150, 190);
    private static final Color COLOR_TEXT = new Color(80, 70, 90);

    public GraphicInterface() {
        setTitle(" Segment Intersections");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Fundal principal perlat
        getContentPane().setBackground(new Color(250, 250, 252));
        setLayout(new BorderLayout(15, 15));

        // Drawing Area cu tema deschisă
        Drawing drawingArea = new Drawing(msg -> logArea.append(msg + "\n"));
        drawingArea.setBackground(Color.WHITE);
        drawingArea.setBorder(new LineBorder(COLOR_PASTEL_PINK, 5, true));

        // Sidebar - Panou cu gradient sau culoare solidă soft
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(300, 750));
        sidebar.setBackground(COLOR_PASTEL_PINK);
        sidebar.setBorder(new EmptyBorder(30, 20, 30, 20));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Controls");
        title.setForeground(COLOR_TEXT);
        title.setFont(new Font("Segoe UI", Font.ITALIC | Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Butoane stilizate
        JButton btnCalc = createGirlyButton("FIND INTERSECTIONS", COLOR_ACCENT_ROSE);
        btnCalc.addActionListener(e -> drawingArea.gasesteIntersectii());


        JButton btnReset = createGirlyButton("RESET CANVAS", new Color(220, 220, 220));
        btnReset.addActionListener(e -> {
            drawingArea.reset();
            logArea.setText("");
        });

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(255, 255, 255, 180));
        logArea.setForeground(COLOR_TEXT);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        logArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(COLOR_ACCENT_ROSE, 1), "Activity Log", 0, 0,
                new Font("Segoe UI", Font.BOLD, 12), COLOR_TEXT));
        logScroll.setOpaque(false);
        logScroll.getViewport().setOpaque(false);

        // Adăugare elemente în sidebar
        sidebar.add(title);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(btnCalc);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(btnReset);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(logScroll);

        add(sidebar, BorderLayout.WEST);
        add(drawingArea, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton createGirlyButton(String text, Color bg) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20); // Margini rotunjite
                super.paintComponent(g);
                g2.dispose();
            }
        };
        btn.setMaximumSize(new Dimension(260, 50));
        btn.setBackground(bg);
        btn.setForeground(COLOR_TEXT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorder(new EmptyBorder(10, 10, 10, 10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efect de hover simplu
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bg.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bg);
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        // Look and Feel mai modern pentru ferestre
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        SwingUtilities.invokeLater(GraphicInterface::new);
    }
}