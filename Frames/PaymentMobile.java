package Frames;
import Classes.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class PaymentMobile extends JFrame implements ActionListener {
    private JPanel panel;
    private JTextField cardNumberField, expiryField, cvcField, holderNameField;
    private JTextArea additionalInfoArea;
    private ImageIcon bkashIcon, nagadIcon, rocketIcon, upayIcon;
    private JButton cardPaymentButton, mobilePaymentButton, bkashButton, nagadButton, rocketButton, upayButton;
    private JLabel titleLabel;
    private Color lightPurple, lightBlue, darkBlue;
    private JComboBox<String> paymentMethodComboBox;
    

    public PaymentMobile() {
        super("MOBILE PAYMENT");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lightPurple = new Color(200, 191, 231);
        lightBlue = new Color(173, 177, 255);
        darkBlue = new Color(0, 12, 123);

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 800, 425);
        panel.setBackground(Color.WHITE);

        titleLabel = new JLabel("MOBILE PAYMENT SELECT");
        titleLabel.setFont(new Font("Helvetica", Font.BOLD, 25));
        titleLabel.setBounds(160, 0, 370, 150);
        panel.add(titleLabel);

        cardPaymentButton = new JButton("Card Payment");
        cardPaymentButton.setBounds(0, 130, 320, 30);
        cardPaymentButton.setBackground(darkBlue);
        cardPaymentButton.setForeground(Color.WHITE);
        cardPaymentButton.addActionListener(this);
        panel.add(cardPaymentButton);

        mobilePaymentButton = new JButton("Mobile Payment");
        mobilePaymentButton.setBounds(325, 130, 326, 30);
        mobilePaymentButton.setBackground(darkBlue);
        mobilePaymentButton.setForeground(Color.WHITE);
        mobilePaymentButton.addActionListener(this);
        panel.add(mobilePaymentButton);

        bkashIcon = new ImageIcon("Image/bkash.png");
        bkashButton = new JButton(bkashIcon);
        bkashButton.setBounds(100, 210, 150, 78);
        bkashButton.addActionListener(this);
        panel.add(bkashButton);

        nagadIcon = new ImageIcon("Image/nagad.png");
        nagadButton = new JButton(nagadIcon);
        nagadButton.setBounds(400, 210, 150, 78);
        nagadButton.addActionListener(this);
        panel.add(nagadButton);

        rocketIcon = new ImageIcon("Image/rocket.png");
        rocketButton = new JButton(rocketIcon);
        rocketButton.setBounds(100, 330, 150, 75);
        rocketButton.addActionListener(this);
        panel.add(rocketButton);

        upayIcon = new ImageIcon("Image/upay.png");
        upayButton = new JButton(upayIcon);
        upayButton.setBounds(400, 330, 150, 75);
        upayButton.addActionListener(this);
        panel.add(upayButton);

        this.add(panel);
        this.setVisible(true);
        this.setSize(650, 500);
        this.setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == bkashButton || ae.getSource() == nagadButton || ae.getSource() == rocketButton || ae.getSource() == upayButton) {
            PaymentMb2 paymentMb2 = new PaymentMb2();
            paymentMb2.setVisible(true);
            this.setVisible(false);
        }

        if (ae.getSource() == cardPaymentButton) {
            PaymentCard paymentCard = new PaymentCard();
            paymentCard.setVisible(true);
            this.setVisible(false);
        }
    }
}
