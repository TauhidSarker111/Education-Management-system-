package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.swing.border.LineBorder;






public class Courses extends JFrame implements MouseListener,ActionListener {

    JPanel mainpanel,profilePanel;
    Color maincolor, btncolor,scrlcolor;
    Icon gifIcon;
    JLabel backgroundimglb,gifLabel,backgroundimglb2,rlb1,rlb2,rlb3,rlb4,rlb5,rlb6;
    ImageIcon backgroundimg,backgroundimg2,r1,r2,r3,r4,r5,r6;
    JScrollPane scrollPane;
    JButton signOut,backbt,profile,read1,read2,read3,read4,read5,read6,head;
    GradientColor g1;

  
     public Courses ()

     {

        //for Frame
        super("THE SARKER ACADEMY - Courses");
        this.setSize(1190,760);
        this.setLocation(100, 80);

        //for color 
        maincolor = new Color(255, 255, 255);
        btncolor =new Color(167,0,250);
        scrlcolor =new Color(34,18,58);


   


        //for panel (code for inside frame)
        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setLayout(new FlowLayout()); 
        mainpanel.setBackground(scrlcolor);
        mainpanel.setPreferredSize(new Dimension(1180, 1640));



 //for 1st background image
        backgroundimg = new ImageIcon("Image/file (13).png");
        backgroundimglb = new JLabel(backgroundimg);
        backgroundimglb.setBounds(0, 0, 1170, 730);
        mainpanel.add(backgroundimglb);


 //for background image 2
        backgroundimg2 = new ImageIcon("Image/content-01.jpg");
        backgroundimglb2 = new JLabel(backgroundimg2);
        backgroundimglb2.setBounds(1170, 730, 1280, 1327);
        mainpanel.add(backgroundimglb2);

//signOut button
        signOut = new JButton("SIGN OUT");
        signOut.setOpaque(false);
        signOut.setContentAreaFilled(false);
        signOut.setForeground(Color.WHITE);
        signOut.setBorderPainted(false);
        signOut.setFocusable(false);
        signOut.setFont(new Font("Helvetica", Font.BOLD, 15));
        signOut.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        signOut.setBounds(985, 20, 130, 40); // Adjusted position
        signOut.addActionListener(this);
        backgroundimglb.add(signOut);


//backbt button
        backbt = new JButton("    ");
        backbt.setOpaque(false);
        backbt.setContentAreaFilled(false);
        backbt.setForeground(Color.WHITE);
        backbt.setBorderPainted(false);
        backbt.setFocusable(false);
        backbt.setFont(new Font("Helvetica", Font.BOLD, 15));
        backbt.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backbt.setBounds(2, 8, 80, 80); // Adjusted position
        backbt.addActionListener(this);
        backgroundimglb.add(backbt);



//backbt button
        profile = new JButton("      ");
        profile.setOpaque(false);
        profile.setContentAreaFilled(false);
        profile.setForeground(Color.WHITE);
        profile.setBorderPainted(false);
        profile.setFocusable(false);
        profile.setFont(new Font("Helvetica", Font.BOLD, 15));
        profile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        profile.setBounds(890, 8, 80, 80); // Adjusted position
        profile.addActionListener(this);
        backgroundimglb.add(profile);
 



  

//for gif
        JLabel gifLabel = new JLabel();
        Icon gifIcon = new ImageIcon("image/output-onlinegiftools-ezgif.com-resize.gif");
        gifLabel.setIcon(gifIcon);
        gifLabel.setBounds(400,180,680,680);
        gifLabel.setPreferredSize(new Dimension(328,184));
        backgroundimglb.add(gifLabel);



 //for header

      head = new JButton("COURSES");
      head.setBounds(505,0,250,60);
      head.setBackground(btncolor);
      head.setForeground(Color.WHITE);
      head.setBorderPainted(false);
      head.setFocusable(false);
      head.setFont(new Font("Helvetica", Font.PLAIN, 23));
      head.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      head.addActionListener(this);
      backgroundimglb2.add(head);



           //for background image 2
       /* r1 = new ImageIcon("Image/Class-11-12-Biology.jpg");
        rlb1 = new JLabel(r1);
        rlb1.setBounds(140,500, 200, 240);
        backgroundimglb2.add(rlb1); */

         //for background image 2
        r2 = new ImageIcon("Image/class 6.jpg");
        rlb2 = new JLabel(r2);
        rlb2.setBounds(100, 105, 540, 260);
        backgroundimglb2.add(rlb2);


         //for background image 2
        r3 = new ImageIcon("Image/class 7.jpg");
        rlb3 = new JLabel(r3);
        rlb3.setBounds(610, 105, 540, 260);
        backgroundimglb2.add(rlb3);


         //for background image 2
      /*  r4 = new ImageIcon("Image/Chemistry_1st_Paper_For_Class_XI_XII-Md_Nurul_Islam-ade31-344813.jpg");
        rlb4 = new JLabel(r4);
        rlb4.setBounds(940, 120, 540, 260);
        backgroundimglb2.add(rlb4);*/


         //for background image 2
        r5 = new ImageIcon("Image/class 8.jpg");
        rlb5 = new JLabel(r5);
        rlb5.setBounds(100, 485, 540, 260);
        backgroundimglb2.add(rlb5);

         //for background image 2
        r6 = new ImageIcon("Image/class 9-10.jpg");
        rlb6 = new JLabel(r6);
        rlb6.setBounds(610, 485, 540, 260);
        backgroundimglb2.add(rlb6);




 //raed me button 




      read2 = new JButton("ENROLL");
      read2.setBounds(340,380,100,47);
      read2.setBackground(btncolor);
      read2.setForeground(Color.WHITE);
      read2.setBorderPainted(false);
      read2.setFocusable(false);
      read2.setFont(new Font("Helvetica", Font.PLAIN, 14));
      read2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      read2.addActionListener(this);
      backgroundimglb2.add(read2);


      read3 = new JButton("ENROLL");
      read3.setBounds(780,380,100,47);
      read3.setBackground(btncolor);
      read3.setForeground(Color.WHITE);
      read3.setBorderPainted(false);
      read3.setFocusable(false);
      read3.setFont(new Font("Helvetica", Font.PLAIN, 14));
      read3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      read3.addActionListener(this);
      backgroundimglb2.add(read3);



      read5 = new JButton("ENROLL");
      read5.setBounds(340,760,100,47);
      read5.setBackground(btncolor);
      read5.setForeground(Color.WHITE);
      read5.setBorderPainted(false);
      read5.setFocusable(false);
      read5.setFont(new Font("Helvetica", Font.PLAIN, 14));
      read5.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      read5.addActionListener(this);
      backgroundimglb2.add(read5);


      read6 = new JButton("ENROLL");
      read6.setBounds(780,760,100,47);
      read6.setBackground(btncolor);
      read6.setForeground(Color.WHITE);
      read6.setBorderPainted(false);
      read6.setFocusable(false);
      read6.setFont(new Font("Helvetica", Font.PLAIN, 14));
      read6.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      read6.addActionListener(this);
      backgroundimglb2.add(read6);


  







        // create the JScrollPane and set its viewport view to the panel
        scrollPane = new JScrollPane(mainpanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        add(scrollPane);

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);





     }





       //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
   


}


public void mouseExited(MouseEvent me)
{  
   
}




//for mouse click action 

public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == backbt) {
        DASHBORD dash = new DASHBORD();
        dash.setVisible(true);
        this.setVisible(false);
    } 


else if (ae.getSource() == profile) {
        ProfileSetting p1 = new ProfileSetting();
        p1.setVisible(true);
    }



    else if (ae.getSource() == signOut) {
        int conf = JOptionPane.showConfirmDialog(
                null,
                "Signing out too early!  Are you sure?",
                "Confirm Sign Out?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (conf == JOptionPane.YES_OPTION) {
            GetStart gts = new GetStart();
            gts.setVisible(true);
            this.setVisible(false);
        } else {
            //do nothing
        }

    } 


//for pdf open button action

    else if (ae.getSource() == read1) {

PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);
    }



     else if (ae.getSource() == read2) {

   PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);
    }


     else if (ae.getSource() == read3) {

       PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);
    }


     else if (ae.getSource() == read4) {


        PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);

    }


         else if (ae.getSource() == read5) {

        PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);
    }
     else if (ae.getSource() == read6) {

       PaymentCard pp1 = new PaymentCard();
            pp1.setVisible(true);
            this.setVisible(false);
    }
   
   


}







}