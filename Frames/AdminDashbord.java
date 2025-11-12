package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;



public class AdminDashbord extends JFrame implements MouseListener, ActionListener {

    JPanel mainpanel;
    Color maincolor, t1color, p1color;
    JLabel header, username, password, backgdimagelabel, sdlabel, usernameLabel,usernamewel;
    ImageIcon backgdimage, logimg, sd, image1, image2, image3;
    Font f1, f2;
    JButton singout, button1, button2;
    
    public AdminDashbord() {

        // Frame setup
        super("ADMIN DASHBOARD");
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
        singout = new JButton("S i g n O u t");
        singout.setBounds(80, 378, 120, 50);
        singout.setContentAreaFilled(false);
        singout.setBorder(new LineBorder(p1color, 0));
        singout.setForeground(Color.WHITE);
        singout.setFocusable(false);
        singout.setFont(new Font("Helvetica", Font.BOLD, 15));
        singout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        singout.addMouseListener(this);
        singout.addActionListener(this);
        mainpanel.add(singout);

        // Background image setup
        backgdimage = new ImageIcon("Image/ADMIN DASHBORD.png");
        backgdimagelabel = new JLabel(backgdimage);
        backgdimagelabel.setBounds(0, 0, 1170, 715);
        mainpanel.add(backgdimagelabel);


        // Load and resize images
        image1 = new ImageIcon("Image/rsz_usermanagement.png");
        image1 = new ImageIcon(image1.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH));
        image2 = new ImageIcon("Image/rsz_2notice.png");
        image2 = new ImageIcon(image2.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH));


        // Create buttons with resized images
        button1 = new JButton(image1);
        button1.setBounds(365, 405, 300, 200);
        button1.addActionListener(this);
        button1.setFocusable(false);
        button1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainpanel.add(button1);

        button2 = new JButton(image2);
        button2.setBounds(695, 405, 300, 200);
        button2.addActionListener(this);
        button2.setFocusable(false);
        mainpanel.add(button2);




        this.add(mainpanel);
    }



  //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}
    public void mouseEntered(MouseEvent me)
{
   


      if(me.getSource()==singout)
    {
        singout.setForeground(Color.RED);
    }



}
public void mouseExited(MouseEvent me)
{  
   

     if(me.getSource()==singout) 
    {
        singout.setForeground(Color.WHITE);

    }

    


 
}






//for mouse click action 

public void actionPerformed(ActionEvent ae)

{
   



   if (ae.getSource() == singout) {
        GetStart p1 = new GetStart();
        p1.setVisible(true);
        this.setVisible(false);
    }


    
          if (ae.getSource() == button1) {
        UserDataTable p2 = new UserDataTable();
        p2.setVisible(true);
        this.setVisible(false);

    }


      if (ae.getSource() == button2) {
        Notice p1 = new Notice();
        p1.setVisible(true);

    }



    }







}






