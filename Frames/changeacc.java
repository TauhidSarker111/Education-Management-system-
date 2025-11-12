package Frames;
import Classes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;

public class changeacc extends JFrame implements MouseListener, ActionListener {

    JPanel mainpanel, passwordPanel;
    Color maincolor, btncolor, singbtncolor;
    JLabel backgroundimglb;
    ImageIcon backgroundimg;
    JButton chg, del;
    JTextField usernameField;
    JPasswordField oldPasswordField, newPasswordField;
    JLabel usernameLabel, oldPasswordLabel, newPasswordLabel;
    JButton changePasswordButton;
    private Account account;

    public changeacc() {



        // for Frame
        super("Profile Setting");
        this.setSize(520, 450);
        this.setLocation(550, 230);

        account = new Account();

        // for color
        maincolor = new Color(255, 255, 255);
        btncolor = new Color(6,57,112);
        singbtncolor = new Color(215, 95, 83);

        // for panel (code for inside frame)
        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setBackground(btncolor);

        // Initialize password change panel
        initializePasswordPanel();

        this.add(mainpanel);
    }

    private void initializePasswordPanel() {
        passwordPanel = new JPanel();
        passwordPanel.setLayout(null);
        passwordPanel.setBounds(50, 50, 400, 300);
        passwordPanel.setBackground(Color.lightGray);

        // Username label and text field
        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 50, 100, 30);
        usernameField = new JTextField();
        usernameField.setBounds(160, 50, 200, 30);

        // Old password label and password field
        oldPasswordLabel = new JLabel("Old Password:");
        oldPasswordLabel.setBounds(50, 100, 100, 30);
        oldPasswordField = new JPasswordField();
        oldPasswordField.setBounds(160, 100, 200, 30);

        // New password label and password field
        newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setBounds(50, 150, 100, 30);
        newPasswordField = new JPasswordField();
        newPasswordField.setBounds(160, 150, 200, 30);

        // Button to change password
        changePasswordButton = new JButton("Change Password");
        changePasswordButton.setBounds(120, 200, 160, 30);
        changePasswordButton.setBackground(Color.RED);
        changePasswordButton.setForeground(Color.WHITE);
        changePasswordButton.addActionListener(this);

        // Add components to the password panel
        passwordPanel.add(usernameLabel);
        passwordPanel.add(usernameField);
        passwordPanel.add(oldPasswordLabel);
        passwordPanel.add(oldPasswordField);
        passwordPanel.add(newPasswordLabel);
        passwordPanel.add(newPasswordField);
        passwordPanel.add(changePasswordButton);

        // Add password panel to the main panel
        mainpanel.add(passwordPanel);
    }

    // for mouse action carsore
    public void mouseClicked(MouseEvent me) {
    }

    public void mousePressed(MouseEvent me) {
    }

    public void mouseReleased(MouseEvent me) {
    }

    public void mouseEntered(MouseEvent me) {
    }

    public void mouseExited(MouseEvent me) {
    }

    // for mouse click action
      public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == changePasswordButton) {
            String username = usernameField.getText();
            String oldPassword = new String(oldPasswordField.getPassword());
            String newPassword = new String(newPasswordField.getPassword());

            if (username.isEmpty() || oldPassword.isEmpty() || newPassword.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
            } else if (newPassword.length() < 6 || newPassword.length() > 18) {
                JOptionPane.showMessageDialog(null, "Password must be within 6-18 characters");
                newPasswordField.setText("");
            } else {
                // Call the updatePassword method of the Account instance
                boolean passwordChanged = account.updatePassword(username, oldPassword, newPassword);
                if (passwordChanged) {
                    JOptionPane.showMessageDialog(null, "Password successfully changed");
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to change password");
                }
            }
        }
    }
}