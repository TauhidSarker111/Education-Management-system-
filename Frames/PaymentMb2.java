package Frames;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class PaymentMb2 extends JFrame implements MouseListener, ActionListener {
    private JPanel panel;
    private JTextField mobileNumberField, pinField, nameField;
    private JTextArea additionalInfoArea;
    private ImageIcon img, nagad, bkash, upay, rocket;
    private JButton cardPaymentButton, mobilePaymentButton, confirmButton;
    private JLabel paymentGatewayLabel, courseFeeLabel;
    private Color lightPurple, lightBlue, darkBlue;
    private JComboBox<String> comboBox;
    private JPasswordField pinPasswordField;

    public PaymentMb2() {
        super("MOBILE PAYMENT");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lightPurple = new Color(200, 191, 231);
        lightBlue = new Color(173, 177, 255);
        darkBlue = new Color(0, 12, 123);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 425);
        panel.setBackground(Color.WHITE);

        paymentGatewayLabel = new JLabel("PAYMENT GATEWAY");
        paymentGatewayLabel.setFont(new Font("Helvetica", Font.BOLD, 25));
        paymentGatewayLabel.setBounds(196, 0, 300, 150);
        panel.add(paymentGatewayLabel);

        cardPaymentButton = new JButton("Card Payment");
        cardPaymentButton.setBounds(0, 130, 320, 30);
        cardPaymentButton.setBackground(darkBlue);
        cardPaymentButton.setForeground(Color.WHITE);
        panel.add(cardPaymentButton);

        mobilePaymentButton = new JButton("Mobile Payment");
        mobilePaymentButton.setBounds(325, 130, 326, 30);
        mobilePaymentButton.setBackground(darkBlue);
        mobilePaymentButton.setForeground(Color.WHITE);
        mobilePaymentButton.addActionListener(this);
        panel.add(mobilePaymentButton);

        mobileNumberField = new JTextField("Enter Your Mobile Number");
        mobileNumberField.setBounds(210, 180, 200, 30);
        mobileNumberField.addMouseListener(this);
        panel.add(mobileNumberField);

        pinPasswordField = new JPasswordField("Enter Your Pin");
        pinPasswordField.setBounds(210, 240, 200, 30);
        pinPasswordField.addMouseListener(this);
        panel.add(pinPasswordField);

        nameField = new JTextField("Enter Your Name");
        nameField.setBounds(210, 300, 200, 30);
        nameField.addMouseListener(this);
        panel.add(nameField);

        confirmButton = new JButton("Confirm");
        confirmButton.setBounds(237, 380, 150, 30);
        confirmButton.setBackground(Color.WHITE);
        confirmButton.addActionListener(this);
        panel.add(confirmButton);

        courseFeeLabel = new JLabel("COURSE FEE: 1200TK");
        courseFeeLabel.setFont(new Font("Helvetica", Font.BOLD, 14));
        courseFeeLabel.setBounds(236, 340, 200, 30);
        panel.add(courseFeeLabel);

        this.add(panel);
        this.setVisible(true);
        this.setSize(650, 500);
        this.setLocationRelativeTo(null);
    }

    public void mouseClicked(MouseEvent me) {
        JTextField source = (JTextField) me.getSource();
        if (source.getText().equals("Enter Your Mobile Number") || source.getText().equals("Enter Your Pin") || source.getText().equals("Enter Your Name")) {
            source.setText("");
        }
    }

    public void mousePressed(MouseEvent me) {}

    public void mouseReleased(MouseEvent me) {}

    public void mouseEntered(MouseEvent me) {}

    public void mouseExited(MouseEvent me) {}

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == confirmButton) {
            String mobileNumber = mobileNumberField.getText();
            String pin = String.valueOf(pinPasswordField.getPassword());
            String name = nameField.getText();
            if (mobileNumber.isEmpty() || pin.isEmpty() || name.isEmpty() || mobileNumber.equals("Enter Your Mobile Number") || pin.equals("Enter Your Pin") || name.equals("Enter Your Name")) {
                JOptionPane.showMessageDialog(this, "Invalid Information");
            } else {
                JOptionPane.showMessageDialog(this, "Payment Successful");

                
                DASHBORD1 course = new DASHBORD1();
                course.setVisible(true);
                this.setVisible(false);

            }
        }

        if (ae.getSource() == mobilePaymentButton) {
            PaymentMobile paymentMobile = new PaymentMobile();
            paymentMobile.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == cardPaymentButton) {
            PaymentCard paymentCard = new PaymentCard();
            paymentCard.setVisible(true);
            this.setVisible(false);
        }
    }
}
