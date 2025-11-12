package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;





public class ProfileSetting extends JFrame implements MouseListener,ActionListener {

    JPanel mainpanel;
    Color maincolor, btncolor, singbtncolor;
    JLabel backgroundimglb, usernameLabel;
    ImageIcon backgroundimg;
    JButton chg, del;
    Account acc = new Account();

 
     public ProfileSetting ()

     {

        //for Frame
        super("Profile Setting");
        this.setSize(920,620);
        this.setLocation(240, 150);
       

        //for color 
        maincolor = new Color(255, 255, 255);
        btncolor =new Color(167,0,250);
        singbtncolor =new Color(215,95,83);



        //for panel (code for inside frame)
        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setBackground(maincolor);



 //for user Name
// Get username from LogIN Page
 this.acc=acc;

//for user Name
usernameLabel = new JLabel("HI "+acc.getUserName() ); // Add space after "HI"
usernameLabel.setBounds(310, 328, 200, 30);
usernameLabel.setForeground(Color.WHITE);
usernameLabel.setFont(new Font("Arial", Font.BOLD, 20));
mainpanel.add(usernameLabel);

      //for chge in button
      chg = new JButton("     ");
      chg.setBounds(340,400,250,50);
      chg.setContentAreaFilled(false);
      chg.setForeground(Color.BLACK);
      chg.setBorder(new LineBorder( btncolor, 0));
      chg.setFocusable(false);
      chg.setFont(new Font("Helvetica", Font.BOLD, 15));
      chg.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      chg.addMouseListener(this);
      chg.addActionListener(this);
      mainpanel.add(chg);


      //for del button
      del = new JButton("   ");
      del.setBounds(340,475,250,50);
      del.setContentAreaFilled(false);
      del.setForeground(Color.BLACK);
      del.setBorder(new LineBorder( btncolor, 0));
      del.setFocusable(false);
      del.setFont(new Font("Helvetica", Font.BOLD, 15));
      del.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      del.addMouseListener(this);
      del.addActionListener(this);
      mainpanel.add(del);




        //for side image
        backgroundimg = new ImageIcon("Image/PROFILESETTING.png");
        backgroundimglb = new JLabel(backgroundimg);
        backgroundimglb.setBounds(0, 0, 910, 600);
        mainpanel.add(backgroundimglb);






        this.add(mainpanel);
        
   
                
        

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

public void actionPerformed(ActionEvent ae)

{


if(ae.getSource()==chg)
    {
        changeacc ch=new changeacc();
        ch.setVisible(true);
        
    }


if(ae.getSource()==del)
    {
        Deleteacc dl=new Deleteacc();
        dl.setVisible(true);
        this.setVisible(false);
        
    }





   
  

}





}