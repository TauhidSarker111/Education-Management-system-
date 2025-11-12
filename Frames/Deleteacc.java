package Frames;
import Classes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Deleteacc extends JFrame implements ActionListener {

    JPanel mainpanel, passwordPanel;
    Color maincolor, btncolor, singbtncolor;
    JLabel backgroundimglb;
    ImageIcon backgroundimg;
    JTextField usernameField;
    JPasswordField newPasswordField;
    JLabel usernameLabel, newPasswordLabel;
    JButton deleteAccountButton;
    private Account account;

    public Deleteacc() {
        super("Profile Setting");
        this.setSize(520, 450);
        this.setLocation(550, 230);

        account = new Account();

        maincolor = new Color(255, 255, 255);
        btncolor = new Color(6,57,112);
        singbtncolor = new Color(215, 95, 83);

        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setBackground(btncolor);

        initializePasswordPanel();

        this.add(mainpanel);
    }

    private void initializePasswordPanel() {
        passwordPanel = new JPanel();
        passwordPanel.setLayout(null);
        passwordPanel.setBounds(50, 50, 400, 300);
        passwordPanel.setBackground(Color.lightGray);

        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 50, 100, 30);
        usernameField = new JTextField();
        usernameField.setBounds(160, 50, 200, 30);

        newPasswordLabel = new JLabel("Password:");
        newPasswordLabel.setBounds(50, 150, 100, 30);
        newPasswordField = new JPasswordField();
        newPasswordField.setBounds(160, 150, 200, 30);

        deleteAccountButton = new JButton("Delete Account");
        deleteAccountButton.setBounds(110, 200, 160, 30);
        deleteAccountButton.setBackground(Color.RED);
        deleteAccountButton.setForeground(Color.WHITE);
        deleteAccountButton.addActionListener(this);

        passwordPanel.add(usernameLabel);
        passwordPanel.add(usernameField);
        passwordPanel.add(newPasswordLabel);
        passwordPanel.add(newPasswordField);
        passwordPanel.add(deleteAccountButton);

        mainpanel.add(passwordPanel);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == deleteAccountButton) {
            String username = usernameField.getText();
            String password = new String(newPasswordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
            } else {
                boolean accountDeleted = account.deleteAccount(username, password);
                if (accountDeleted) {
                    JOptionPane.showMessageDialog(null, "Account successfully deleted");
                    GetStart gt=new GetStart();
                    gt.setVisible(true);
                    this.setVisible(false);
                  
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to delete account");
                }
            }
        }
    }
}
