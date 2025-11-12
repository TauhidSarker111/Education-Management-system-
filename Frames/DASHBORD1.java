package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;
import java.util.ArrayList; // Import ArrayList
import java.util.LinkedList; // Import LinkedList
import java.util.Iterator; // Import Iterator
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;


public class DASHBORD1 extends JFrame implements MouseListener, ActionListener {

    JPanel mainpanel;
    Color maincolor, t1color, p1color;
    JLabel header, username, password, profileimagelabel, sdlabel, usernameLabel,usernamewel;
    ImageIcon profileimage, logimg, sd, image1, image2, image3;
    Font f1, f2;
    JTextField noticeTextField1,noticeTextField2,noticeTextField3;
    JPasswordField passwordfd;
    JButton pro, login, adpn, button1, button2, button3,logout;
    GradientColor g1;
    JTextArea noticeTextArea;
    Account account;
    ArrayList<String> notices; // Store notices in an ArrayList

    public DASHBORD1() {

        // Frame setup
        super("DASHBOARD");
        this.setSize(1180, 750);
        this.setLocation(100, 80);
       

        // Color setup
        maincolor = new Color(245, 245, 245);
        t1color = new Color(171, 0, 212);
        p1color = new Color(136, 85, 210);

        // Font setup
        f1 = new Font("Broadway", Font.BOLD, 40);
        f2 = new Font("Arial", Font.PLAIN, 18);

        // Panel setup
        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setBackground(maincolor);



        // Button setup
        pro = new JButton("S e t t i n g");
        pro.setBounds(80, 378, 120, 50);
        pro.setContentAreaFilled(false);
        pro.setBorder(new LineBorder(p1color, 0));
        pro.setForeground(Color.WHITE);
        pro.setFocusable(false);
        pro.setFont(new Font("Helvetica", Font.BOLD, 15));
        pro.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        pro.addMouseListener(this);
        pro.addActionListener(this);
        mainpanel.add(pro);

        // Button setup
        logout = new JButton("S i g n  0 u t");
        logout.setBounds(80, 450, 120, 50);
        logout.setContentAreaFilled(false);
        logout.setBorder(new LineBorder(p1color, 0));
        logout.setForeground(Color.WHITE);
        logout.setFocusable(false);
        logout.setFont(new Font("Helvetica", Font.BOLD, 15));
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addMouseListener(this);
        logout.addActionListener(this);
        mainpanel.add(logout);

        // Background image setup
        profileimage = new ImageIcon("Image/rsz_untitled-7.png");
        profileimagelabel = new JLabel(profileimage);
        profileimagelabel.setBounds(0, 0, 1170, 715);
        mainpanel.add(profileimagelabel);



        // Label setup
        account = new Account();

        String username = getUsernameFromAccount(); // Call method to get username
        usernameLabel = new JLabel();
        usernameLabel.setText("HI " + username);
        usernameLabel.setBounds(130, 230, 200, 30);
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        profileimagelabel.add(usernameLabel);

        //FOE AFTER WELCOME
        usernamewel = new JLabel();
        usernamewel.setText( username);
        usernamewel.setBounds(450, 195, 200, 30);
        usernamewel.setForeground(Color.YELLOW);
        usernamewel.setFont(new Font("Arial", Font.BOLD, 30));
        profileimagelabel.add(usernamewel);


        // Load and resize images
        image1 = new ImageIcon("Image/rsz_2courses_logo.png");
        image1 = new ImageIcon(image1.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH));
        image2 = new ImageIcon("Image/rsz_2laibery_logo.png");
        image2 = new ImageIcon(image2.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH));
        image3 = new ImageIcon("Image/rsz_11routine.png");
        image3 = new ImageIcon(image3.getImage().getScaledInstance(220, 140, Image.SCALE_SMOOTH));

        // Create buttons with resized images
        button1 = new JButton(image1);
        button1.setBounds(270, 405, 300, 200);
        button1.addActionListener(this);
        button1.setFocusable(false);
        button1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainpanel.add(button1);

        button2 = new JButton(image2);
        button2.setBounds(580, 405, 300, 200);
        button2.addActionListener(this);
        button2.setFocusable(false);
        mainpanel.add(button2);

        button3 = new JButton(image3);
        button3.setBounds(900, 137, 220, 140);
        button3.addActionListener(this);
        mainpanel.add(button3);


        // Create JTextFields modified to display notices
noticeTextField1 = new JTextField();
noticeTextField1.setBounds(970, 518, 400, 30); // Adjust bounds
noticeTextField1.setEditable(false);
noticeTextField1.setForeground(Color.YELLOW);
noticeTextField1.setBorder(null);
noticeTextField1.setFont(new Font("Arial", Font.BOLD, 12));
noticeTextField1.setOpaque(false);
profileimagelabel.add(noticeTextField1);

noticeTextField2 = new JTextField();
noticeTextField2.setBounds(970, 443, 400, 30); // Adjust bounds
noticeTextField2.setEditable(false);
noticeTextField2.setForeground(Color.YELLOW);
noticeTextField2.setBorder(null);
noticeTextField2.setFont(new Font("Arial", Font.BOLD, 12));
noticeTextField2.setOpaque(false);
profileimagelabel.add(noticeTextField2);

noticeTextField3 = new JTextField();
noticeTextField3.setBounds(970, 368, 400, 30); // Adjust bounds
noticeTextField3.setEditable(false);
noticeTextField3.setForeground(Color.YELLOW);
noticeTextField3.setBorder(null);
noticeTextField3.setFont(new Font("Arial", Font.BOLD, 12));
noticeTextField3.setOpaque(false);
profileimagelabel.add(noticeTextField3);

// Load and display last three notices
loadLastThreeNotices();   












        this.add(mainpanel);
    }


private String getUsernameFromAccount() {
        
        return account.getUserName(); //replace with appropriate method call
    }


private void loadLastThreeNotices() {
    try (BufferedReader reader = new BufferedReader(new FileReader("./Datas/notices.txt"))) {
        String line;
        LinkedList<String> lastThreeNotices = new LinkedList<>(); // Store last three notices
        while ((line = reader.readLine()) != null) {
            if (lastThreeNotices.size() == 3) {
                lastThreeNotices.removeFirst(); // Remove the oldest notice
            }
            lastThreeNotices.addLast(line); // Add notice to the end of the list
        }

        // Set the text of JTextFields with the last three notices
        Iterator<String> iterator = lastThreeNotices.iterator();
        if (iterator.hasNext()) {
            noticeTextField1.setText(iterator.next());
        }
        if (iterator.hasNext()) {
            noticeTextField2.setText(iterator.next());
        }
        if (iterator.hasNext()) {
            noticeTextField3.setText(iterator.next());
        }
    } catch (IOException e) {
        e.printStackTrace(); // Print the stack trace of the caught exception for debugging
    }
}





  //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
   


      if(me.getSource()==logout)
    {
        logout.setForeground(Color.RED);
    }

    else if(me.getSource()==pro)
    {
        pro.setForeground(Color.BLACK);
    }


}
public void mouseExited(MouseEvent me)
{  
   

     if(me.getSource()==logout) 
    {

        logout.setForeground(Color.WHITE);

    }

       else if(me.getSource()==pro)
    {
        pro.setForeground(Color.WHITE);
    }


 
}






//for mouse click action 

public void actionPerformed(ActionEvent ae)

{
   



   if (ae.getSource() == pro) {
        ProfileSetting p1 = new ProfileSetting();
        p1.setVisible(true);
    }


    
          if (ae.getSource() == button1) {
        Courses p2 = new Courses();
        p2.setVisible(true);
        this.setVisible(false);

    }


      if (ae.getSource() == button2) {
        library p1 = new library();
        p1.setVisible(true);
        this.setVisible(false);

    }


          if (ae.getSource() == button3) {
        Rutine p2 = new Rutine();
        p2.setVisible(true);
       

    }

    if (ae.getSource() == logout) {
    Singin sin = new Singin();
    sin.setVisible(true);
    this.setVisible(false);

    }








}






}