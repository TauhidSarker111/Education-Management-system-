package Frames;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;

public class Rutine extends JFrame implements MouseListener, ActionListener {

    JButton back;
    ImageIcon bkashIcon;
    JPanel panel;
    Color p1color;

    public Rutine() {

        super("MOBILE PAYMENT");

        p1color = new Color(136, 85, 210);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 425);
        panel.setBackground(Color.WHITE);

        // Button setup
        back = new JButton("B A C K");
        back.setBounds(10, 10, 120, 50);
        back.setContentAreaFilled(false);
        back.setBorder(new LineBorder(p1color, 3));
        back.setForeground(Color.BLACK);
        back.setFocusable(false);
        back.setFont(new Font("Helvetica", Font.BOLD, 15));
        back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        back.addMouseListener(this);
        back.addActionListener(this);
        panel.add(back);

        // Displaying image using a JLabel
        JLabel imageLabel = new JLabel();
        bkashIcon = new ImageIcon("Image/rsz_1screenshot_2024-05-19_053945.png");
        imageLabel.setIcon(bkashIcon);
        imageLabel.setBounds(0, 0, 650, 500);
        panel.add(imageLabel);

        this.add(panel);
        this.setVisible(true);
        this.setSize(660, 530);
        this.setLocationRelativeTo(null);
    }

    // For mouse action cursor
    @Override
    public void mouseClicked(MouseEvent me) {}

    @Override
    public void mousePressed(MouseEvent me) {}

    @Override
    public void mouseReleased(MouseEvent me) {}

    @Override
    public void mouseEntered(MouseEvent me) {
        if (me.getSource() == back) {
            back.setForeground(Color.BLUE);
        }
    }

    @Override
    public void mouseExited(MouseEvent me) {
        if (me.getSource() == back) {
            back.setForeground(Color.BLACK);
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            DASHBORD1 p1 = new DASHBORD1(); 
            p1.setVisible(true);
            this.setVisible(false);
        }
    }
}
