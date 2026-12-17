import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.Border;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 3b. Ana uygulama sınıfı
 * 1a. JFrame ana penceredir.
 */
public class PaintApp extends JFrame implements ActionListener {

    private DrawingPanel drawingPanel;

    // 1c. Renk butonları  /  1d. Clear butonu
    private JButton blackButton;
    private JButton redButton;
    private JButton blueButton;
    private JButton greenButton;
    private JButton clearButton;

    private Border normalBorder;   // seçili olmayan butonun kenarlığı

    public PaintApp() {
        super("Simple Paint Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 1b. Çizim tuvali
        drawingPanel = new DrawingPanel();

        // Üstteki buton çubuğu
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        buttonPanel.setBackground(new Color(225, 225, 225));

        blackButton = createButton("Black", buttonPanel);
        redButton   = createButton("Red", buttonPanel);
        blueButton  = createButton("Blue", buttonPanel);
        greenButton = createButton("Green", buttonPanel);
        clearButton = createButton("Clear", buttonPanel);

        normalBorder = blackButton.getBorder();

        add(buttonPanel, BorderLayout.NORTH);
        add(drawingPanel, BorderLayout.CENTER);

        // 4c. Başlangıçta seçili renk (Black) işaretli
        showSelectedColor(blackButton);

        setSize(600, 450);
        setLocationRelativeTo(null);
    }

    private JButton createButton(String text, JPanel panel) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.addActionListener(this);
        panel.add(button);
        return button;
    }

    // 4b / 5c. Uygulama yeniden başlatılmadan renk değişir
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == blackButton) {
            drawingPanel.setCurrentColor(Color.BLACK);
            showSelectedColor(blackButton);
        } else if (source == redButton) {
            drawingPanel.setCurrentColor(Color.RED);
            showSelectedColor(redButton);
        } else if (source == blueButton) {
            drawingPanel.setCurrentColor(Color.BLUE);
            showSelectedColor(blueButton);
        } else if (source == greenButton) {
            drawingPanel.setCurrentColor(Color.GREEN);
            showSelectedColor(greenButton);
        } else if (source == clearButton) {
            drawingPanel.clear();   // 4a / 5d
        }
    }

    // 4c. Seçili rengin butonu kalın kenarlıkla gösterilir
    private void showSelectedColor(JButton selected) {
        JButton[] colorButtons = { blackButton, redButton, blueButton, greenButton };
        for (JButton b : colorButtons) {
            b.setBorder(normalBorder);
        }
        selected.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(drawingPanel.getCurrentColor(), 2),
                BorderFactory.createEmptyBorder(2, 10, 2, 10)));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PaintApp().setVisible(true));
    }
}
