package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;

public class Singin extends JFrame implements MouseListener,ActionListener{

    JPanel sinpanel;
    JCheckBox rem;
    JTextField userTf;
    JPasswordField passTf;
    Color maincolor, btncolor,forground;
    JLabel backgroundimglb,bottomTxt;
    ImageIcon backgroundimg;
    JButton adminbtn, signIn, bottomBtn;
    JToggleButton passToggle;
    GradientColor g1;


    

public Singin() {

    

    // Set up frame
    super("SIGN IN");
    this.setSize(1170, 750);
    this.setLocation(100, 80);



    // Create and configure panel
    sinpanel = new JPanel();
    sinpanel.setLayout(null);
    sinpanel.setBackground(maincolor);

    //for color 
    maincolor = new Color(255, 255, 255);
    btncolor =new Color(167,0,250);
    forground =new Color(236,143,60);
    


      //for sing in button
      signIn = new JButton("SIGN IN");
      signIn.setBounds(520,518,120,50);
      signIn.setContentAreaFilled(false);
      signIn.setForeground(Color.WHITE);
      signIn.setBorder(new LineBorder( btncolor, 0));
      signIn.setFocusable(false);
      signIn.setFont(new Font("Helvetica", Font.BOLD, 15));
      signIn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      signIn.addMouseListener(this);
      signIn.addActionListener(this);
      sinpanel.add(signIn);

      
      //for sing in button
      adminbtn = new JButton("ADMIN");
      adminbtn.setBounds(620,48,120,50);
      adminbtn.setContentAreaFilled(false);
      adminbtn.setForeground(Color.WHITE);
      adminbtn.setBorder(new LineBorder( btncolor, 0));
      adminbtn.setFocusable(false);
      adminbtn.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 26));
      adminbtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      adminbtn.addMouseListener(this);
      adminbtn.addActionListener(this);
      sinpanel.add(adminbtn);


        //FOR remeber button
        rem = new JCheckBox("Remember me");
        rem.setBounds(430,600,288,20);
        rem.setForeground(btncolor);
        rem.setBackground(Color.BLUE);
        rem.setOpaque(false);
        rem.setFocusable(false);
        rem.setContentAreaFilled(false);
        rem.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,17));
        sinpanel.add(rem);



        //creating the sign in part
        userTf = new JTextField("Your user name");
        userTf.setBounds(440,372,288,40);
        userTf.setForeground(Color.decode("#898c90"));
        userTf.setOpaque(false);
        userTf.setBorder(BorderFactory.createEmptyBorder());
        userTf.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        sinpanel.add(userTf);

               userTf.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(userTf.getText().equals("Your user name")){
                    userTf.setText("");
                    userTf.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(userTf.getText().isEmpty()){
                    userTf.setText("Your user name");
                    userTf.setForeground(Color.decode("#898c90"));
                }
            }
        });


  
       

       //for password feild
        passTf = new JPasswordField("Your password");
        passTf.setBounds(440,455,288,40);
        passTf.setForeground(Color.decode("#898c90"));
        passTf.setOpaque(false);
        passTf.setBorder(BorderFactory.createEmptyBorder());
        passTf.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        passTf.setEchoChar((char)0);
        sinpanel.add(passTf);
        
        passTf.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(passTf.getText().equals("Your password")){
                    passTf.setText("");
                    passTf.setForeground(Color.BLACK);
                    passTf.setEchoChar('\u2022');
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(passTf.getText().equals("")){
                    passTf.setText("Your password");
                    passTf.setForeground(Color.decode("#898c90"));
                    passTf.setEchoChar((char)0);
                }
            }
        });


        final ImageIcon show = new ImageIcon("image/show-01.png");
        final ImageIcon scaledShow = new ImageIcon(show.getImage().getScaledInstance(28, 15, Image.SCALE_SMOOTH));

        final ImageIcon hide = new ImageIcon("image/hide-01.png");
        final ImageIcon scaledHide = new ImageIcon(hide.getImage().getScaledInstance(28, 20, Image.SCALE_SMOOTH));

        passToggle = new JToggleButton();
        passToggle.setBounds(700,457,35,25);
        passToggle.setOpaque(false);
        passToggle.setContentAreaFilled(false);
        passToggle.setBorderPainted(false);
        passToggle.setFocusable(false);
        passToggle.setIcon(scaledHide);
        passToggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        sinpanel.add(passToggle);

        passToggle.addItemListener(new ItemListener() {
          @Override
          public void itemStateChanged(ItemEvent itemEvent) {
            int state = itemEvent.getStateChange();
            if (state == ItemEvent.SELECTED) {
              passToggle.setIcon(scaledShow);
              passTf.setEchoChar((char)0);
            } else {
              passToggle.setIcon(scaledHide);
              passTf.setEchoChar('\u2022');
            }
          }
        });
        





        
        //for bottom text 
        bottomTxt = new JLabel("Don't have an account yet?");
        bottomTxt.setBounds(440,630,210,20);
        bottomTxt.setForeground(btncolor);
        bottomTxt.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
        sinpanel.add(bottomTxt);

        //for singup button
        bottomBtn = new JButton("Sign Up Now.");
        bottomBtn.setBounds(613,630,140,20);
        bottomBtn.setFocusable(false);
        bottomBtn.setContentAreaFilled(false);
        bottomBtn.setBorderPainted(false);
        bottomBtn.setForeground(btncolor);
        bottomBtn.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
        bottomBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bottomBtn.addActionListener(this);
        sinpanel.add(bottomBtn);





    //for side image
    backgroundimg = new ImageIcon("Image/usersin.png");
    backgroundimglb = new JLabel(backgroundimg);
    backgroundimglb.setBounds(0, 0, 1170, 730);
    sinpanel.add(backgroundimglb);




    // Add panel to frame
    this.add(sinpanel);




}




       //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
    if(me.getSource()==signIn)
    {
        signIn.setForeground(Color.BLACK);
    }

   else if(me.getSource()==adminbtn)
    {
        adminbtn.setForeground(Color.BLACK);
    }




}
public void mouseExited(MouseEvent me)
{  
    if(me.getSource()== signIn)
    {
         signIn.setForeground(Color.WHITE);
    }
    
   else if(me.getSource()==adminbtn)
    {
        adminbtn.setForeground(Color.WHITE);
    }

}




//for mouse click action 

public void actionPerformed(ActionEvent ae)

{
 

        String s3=userTf.getText();
        String s4=passTf.getText();

   
  if(ae.getSource()==signIn)
    {
           Account acc=new Account(s3,s4);
               

            if(s3.isEmpty()||s4.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Fill Up All");
            }
            
            else if(acc.checkAccount(s3,s4)==true)
            {
                
              
              DASHBORD Dash=new DASHBORD();
             Dash.setVisible(true);
             this.setVisible(false);
            }
            else
            {
                JOptionPane.showMessageDialog(this,"Incorrect");
            }


    }

    if(ae.getSource()==adminbtn)

   {
        SinginAdmin sinad=new SinginAdmin();
        sinad.setVisible(true);
        this.setVisible(false);
   }


 if (ae.getSource() == bottomBtn) {
            Singup sup = new Singup();
            sup.setVisible(true);
            this.setVisible(false);
        }


}





}