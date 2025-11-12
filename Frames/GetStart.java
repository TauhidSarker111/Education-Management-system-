package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;





public class GetStart extends JFrame implements MouseListener,ActionListener {

    JPanel mainpanel;
    Color maincolor, btncolor,singbtncolor;
    JLabel backgroundimglb;
    ImageIcon backgroundimg;
    JButton btn,signIn;



     public GetStart ()

     {

        //for Frame
        super("THE SARKER ACADEMY - Online Education Platform");
        this.setSize(1180,750);
        this.setLocation(100, 80);

        //for color 
        maincolor = new Color(255, 255, 255);
        btncolor =new Color(167,0,250);
        singbtncolor =new Color(215,95,83);



        //for panel (code for inside frame)
        mainpanel = new JPanel();
        mainpanel.setLayout(null);
        mainpanel.setBackground(maincolor);

   


      //for get satrt button
      btn = new JButton("G E T   S T A R T E D");
      btn.setBounds(187,480,180,47);
      btn.setBackground(btncolor);
      btn.setForeground(Color.WHITE);
      btn.setBorderPainted(false);
      btn.setFocusable(false);
      btn.setFont(new Font("Helvetica", Font.PLAIN, 14));
      btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      btn.addMouseListener(this);
      btn.addActionListener(this);
      mainpanel.add(btn);


      //for sing in button
      signIn = new JButton("SIGN IN");
      signIn.setBounds(910,55,120,50);
      signIn.setContentAreaFilled(false);
      signIn.setForeground(Color.WHITE);
      signIn.setBorder(new LineBorder( btncolor, 3));
      signIn.setFocusable(false);
      signIn.setFont(new Font("Helvetica", Font.BOLD, 15));
      signIn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      signIn.addMouseListener(this);
      signIn.addActionListener(this);
      mainpanel.add(signIn);




        //for side image
        backgroundimg = new ImageIcon("Image/background.png");
        backgroundimglb = new JLabel(backgroundimg);
        backgroundimglb.setBounds(0, 0, 1170, 730);
        mainpanel.add(backgroundimglb);






        this.add(mainpanel);

     }



       //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
    if(me.getSource()==btn)
    {
        btn.setBackground(Color.RED);
        btn.setForeground(Color.WHITE);
    }

    else if(me.getSource()==signIn)
    {

        signIn.setForeground(Color.RED);
    }


}
public void mouseExited(MouseEvent me)
{  
    if(me.getSource()== btn)
    {
         btn.setBackground(btncolor);
         btn.setForeground(Color.WHITE);
    }
    else if(me.getSource()==signIn) 
    {
      signIn.setForeground(Color.WHITE);

    }

}




//for mouse click action 

public void actionPerformed(ActionEvent ae)

{
   
  if(ae.getSource()==btn)
    {
        Singup sup=new Singup();
        sup.setVisible(true);
        this.setVisible(false);
    }

    if(ae.getSource()==signIn)

   {
        Singin sin=new Singin();
        sin.setVisible(true);
        this.setVisible(false);
   }


}





}