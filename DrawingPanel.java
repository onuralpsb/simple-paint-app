import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

/**
 * 3a. DrawingPanel extends JPanel
 * Çizim tuvali. Fare olaylarını MouseListener ve MouseMotionListener ile dinler.
 */
public class DrawingPanel extends JPanel implements MouseListener, MouseMotionListener {

    // 3c. Member variables: seçili renk ve çizim bilgisi
    private Color currentColor;                       // seçili çizim rengi
    private ArrayList<ArrayList<Point>> lines;        // her çizginin noktaları
    private ArrayList<Color> lineColors;              // her çizginin rengi
    private ArrayList<Point> currentLine;             // şu an çizilen çizgi

    // 3d. Constructor
    public DrawingPanel() {
        currentColor = Color.BLACK;
        lines = new ArrayList<ArrayList<Point>>();
        lineColors = new ArrayList<Color>();
        currentLine = null;

        setBackground(Color.WHITE);

        // 2a. Fare olaylarını dinle
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    // 3d. Çizim işlemlerini yöneten metotlar
    public void setCurrentColor(Color color) {
        currentColor = color;
    }

    public Color getCurrentColor() {
        return currentColor;
    }

    // 4a / 5d. Tüm çizimleri siler
    public void clear() {
        lines.clear();
        lineColors.clear();
        currentLine = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        for (int i = 0; i < lines.size(); i++) {
            g2.setColor(lineColors.get(i));
            ArrayList<Point> points = lines.get(i);

            if (points.size() == 1) {   // sadece tıklandıysa nokta çiz
                Point p = points.get(0);
                g2.drawLine(p.x, p.y, p.x, p.y);
            }
            for (int j = 1; j < points.size(); j++) {
                Point a = points.get(j - 1);
                Point b = points.get(j);
                g2.drawLine(a.x, a.y, b.x, b.y);
            }
        }
    }

    // ---------- MouseListener ----------

    @Override
    public void mousePressed(MouseEvent e) {
        // Fareye basınca seçili renkle yeni çizgi başlar
        currentLine = new ArrayList<Point>();
        currentLine.add(e.getPoint());
        lines.add(currentLine);
        lineColors.add(currentColor);
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        currentLine = null;   // fare bırakılınca çizgi biter
    }

    @Override
    public void mouseClicked(MouseEvent e) { }

    @Override
    public void mouseEntered(MouseEvent e) { }

    @Override
    public void mouseExited(MouseEvent e) { }

    // ---------- MouseMotionListener ----------

    // 2b / 2c. Fare basılı sürüklendikçe sürekli çiz
    @Override
    public void mouseDragged(MouseEvent e) {
        if (currentLine != null) {
            currentLine.add(e.getPoint());
            repaint();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) { }
}
