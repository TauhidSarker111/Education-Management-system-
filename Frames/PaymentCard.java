package Frames;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class PaymentCard extends JFrame implements MouseListener, ActionListener {
    JPanel panel;
    JTextField cardNumberField, expirationField, cvvField, holderNameField;
    ImageIcon visaIcon, masterIcon, amcIcon;
    JButton cardPaymentButton, mobilePaymentButton, continueButton,back;
    JLabel paymentLabel, courseFeeLabel;
    Color buttonColor;

    public PaymentCard() {


        super("PAYMENT");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        buttonColor = new Color(0, 12, 123);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 425);
        panel.setBackground(Color.WHITE);

        visaIcon = new ImageIcon("Image/visa.png");
        JLabel visaLabel = new JLabel(visaIcon);
        visaLabel.setBounds(170, 180, 40, 40);
        panel.add(visaLabel);

        masterIcon = new ImageIcon("Image/master.png");
        JLabel masterLabel = new JLabel(masterIcon);
        masterLabel.setBounds(250, 180, 40, 40);
        panel.add(masterLabel);

        amcIcon = new ImageIcon("Image/amc.png");
        JLabel amcLabel = new JLabel(amcIcon);
        amcLabel.setBounds(330, 180, 40, 40);
        panel.add(amcLabel);

        paymentLabel = new JLabel("CARD PAYMENT GATEWAY");
        paymentLabel.setFont(new Font("Helvetica", Font.BOLD, 25));
        paymentLabel.setBounds(170, 0, 350, 150);
        panel.add(paymentLabel);

        cardPaymentButton = new JButton("Card Payment");
        cardPaymentButton.setBounds(0, 130, 320, 30);
        cardPaymentButton.setBackground(buttonColor);
        cardPaymentButton.setForeground(Color.WHITE);
        panel.add(cardPaymentButton);

        mobilePaymentButton = new JButton("Mobile Payment");
        mobilePaymentButton.setBounds(325, 130, 326, 30);
        mobilePaymentButton.setBackground(buttonColor);
        mobilePaymentButton.setForeground(Color.WHITE);
        mobilePaymentButton.addActionListener(this);
        panel.add(mobilePaymentButton);


        back = new JButton("Back");
        back.setBounds(20, 20, 100, 30);
        back.setBackground(buttonColor);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        cardNumberField = new JTextField("Enter Card Number");
        cardNumberField.setBounds(50, 240, 200, 30);
        cardNumberField.addMouseListener(this);
        panel.add(cardNumberField);

        expirationField = new JTextField("MM/YY");
        expirationField.setBounds(50, 300, 200, 30);
        expirationField.addMouseListener(this);
        panel.add(expirationField);

        cvvField = new JTextField("CVC/CVV");
        cvvField.setBounds(330, 300, 200, 30);
        cvvField.addMouseListener(this);
        panel.add(cvvField);

        holderNameField = new JTextField("Enter Holder Name");
        holderNameField.setBounds(330, 240, 200, 30);
        holderNameField.addMouseListener(this);
        panel.add(holderNameField);

        continueButton = new JButton("Continue");
        continueButton.setBounds(260, 420, 100, 30);
        continueButton.setBackground(Color.WHITE);
        continueButton.addActionListener(this);
        panel.add(continueButton);

        this.add(panel);
        this.setVisible(true);
        this.setSize(650, 500);
        this.setLocationRelativeTo(null);

        courseFeeLabel = new JLabel("COURSE FEE: 1200TK");
        courseFeeLabel.setFont(new Font("Helvetica", Font.BOLD, 14));
        courseFeeLabel.setBounds(230, 390, 200, 30);
        panel.add(courseFeeLabel);
    }

    public void mouseClicked(MouseEvent me) {
        JTextField source = (JTextField) me.getSource();
        if (source.getText().equals("Enter Card Number") || source.getText().equals("MM/YY") || source.getText().equals("CVC/CVV") || source.getText().equals("Enter Holder Name")) {
            source.setText("");
        }
    }

    public void mousePressed(MouseEvent me) {}
    public void mouseReleased(MouseEvent me) {}
    public void mouseEntered(MouseEvent me) {}
    public void mouseExited(MouseEvent me) {}

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == continueButton) {
            String cardNumber = cardNumberField.getText();
            String expiration = expirationField.getText();
            String cvv = cvvField.getText();
            String holderName = holderNameField.getText();
            if (cardNumber.isEmpty() || expiration.isEmpty() || cvv.isEmpty() || holderName.isEmpty() || cardNumberField.getText().equals("Enter Card Number") || expirationField.getText().equals("MM/YY") || cvvField.getText().equals("CVC/CVV") || holderNameField.getText().equals("Enter Holder Name")) {
                JOptionPane.showMessageDialog(this, "Invalid Information");
            } else {
                JOptionPane.showMessageDialog(this, "Payment Successful");

                DASHBORD1 coursesWindow = new DASHBORD1();
                coursesWindow.setVisible(true);
                this.setVisible(false);
                
            }
        }

        if (ae.getSource() == mobilePaymentButton) {
            PaymentMobile pp1 = new PaymentMobile();
            pp1.setVisible(true);
            this.setVisible(false);
        }

        if (ae.getSource() == cardPaymentButton) {
            PaymentCard cc1 = new PaymentCard();
            cc1.setVisible(true);
            this.setVisible(false);
        }

         if (ae.getSource() == back) {
            Courses cc1 = new Courses();
            cc1.setVisible(true);
            this.setVisible(false);
        }
    }
}
