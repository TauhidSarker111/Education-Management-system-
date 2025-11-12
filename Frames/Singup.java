package Frames;
import Classes.*;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.LineBorder;



public class Singup extends JFrame implements MouseListener,ActionListener{

    JPanel suppanel;
    Color maincolor, btncolor,forground;
    JLabel backgroundimglb,bottomTxt;
    ImageIcon backgroundimg;
    JButton bottomBtn,adminbtn,regbtn;
    JTextField fullname,email,username,phone;
    JPasswordField passTf;
    JRadioButton r1,r2,r3;
    Account acc;
    



public Singup() {


    // Set up frame
    super("SIGN UP");
    this.setSize(1180, 750);
    this.setLocation(100, 80);


     //for color 
    maincolor = new Color(255, 255, 255);
    btncolor =new Color(167,0,250);
    forground =new Color(236,143,60);



    // Create and configure panel
    suppanel = new JPanel();
    suppanel.setLayout(null);
    suppanel.setBackground(maincolor);


          //creating the sign in part
        fullname = new JTextField("Your Full name");
        fullname.setBounds(440,220,288,40);
        fullname.setForeground(Color.decode("#898c90"));
        fullname.setOpaque(false);
        fullname.setBorder(BorderFactory.createEmptyBorder());
        fullname.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        suppanel.add(fullname);

               fullname.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(fullname.getText().equals("Your Full name")){
                    fullname.setText("");
                    fullname.setForeground(Color.WHITE);
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(fullname.getText().isEmpty()){
                    fullname.setText("Your Full name");
                    fullname.setForeground(Color.decode("#898c90"));
                }
            }
        });


        //creating the sign in part
        email = new JTextField("Your Email");
        email.setBounds(440,285,288,40);
        email.setForeground(Color.decode("#898c90"));
        email.setOpaque(false);
        email.setBorder(BorderFactory.createEmptyBorder());
        email.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        suppanel.add(email);

               email.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(email.getText().equals("Your Email")){
                    email.setText("");
                    email.setForeground(Color.WHITE);
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(email.getText().isEmpty()){
                    email.setText("Your Email");
                    email.setForeground(Color.decode("#898c90"));
                }
            }
        });

       
          //creating the sign in part
        username = new JTextField("Your User name");
        username.setBounds(440,350,288,40);
        username.setForeground(Color.decode("#898c90"));
        username.setOpaque(false);
        username.setBorder(BorderFactory.createEmptyBorder());
        username.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        suppanel.add(username);

               username.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(username.getText().equals("Your User name")){
                    username.setText("");
                    username.setForeground(Color.WHITE);
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(username.getText().isEmpty()){
                    username.setText("Your User name");
                    username.setForeground(Color.decode("#898c90"));
                }
            }
        });




       //for password feild
        passTf = new JPasswordField("Your password");
        passTf.setBounds(440,415,288,40);
        passTf.setForeground(Color.decode("#898c90"));
        passTf.setOpaque(false);
        passTf.setBorder(BorderFactory.createEmptyBorder());
        passTf.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        passTf.setEchoChar((char)0);
        suppanel.add(passTf);
        
        passTf.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(passTf.getText().equals("Your password")){
                    passTf.setText("");
                    passTf.setForeground(Color.WHITE);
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



    //creating the sign in part
        phone = new JTextField("Phone Number");
        phone.setBounds(440,480,288,40);
        phone.setForeground(Color.decode("#898c90"));
        phone.setOpaque(false);
        phone.setBorder(BorderFactory.createEmptyBorder());
        phone.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
        suppanel.add(phone);

               phone.addFocusListener(new FocusListener(){
            @Override
            public void focusGained(FocusEvent e){
                if(phone.getText().equals("Phone Number")){
                    phone.setText("");
                    phone.setForeground(Color.WHITE);
                }
            }
            @Override
            public void focusLost(FocusEvent e){
                if(phone.getText().isEmpty()){
                    phone.setText("Phone Number");
                    phone.setForeground(Color.decode("#898c90"));
                }
            }
        });


      //gender section
		
		r1 = new JRadioButton("Male");
		r1.setBounds(405,523,100,30);
		r1.setOpaque(false);
		r1.setFocusable(false);
		r1.setForeground(Color.WHITE);
		r1.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
		r1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		suppanel.add(r1);
		
		r2 = new JRadioButton("Female");
		r2.setBounds(545,523,100,30);
		r2.setOpaque(false);
		r2.setFocusable(false);
		r2.setForeground(Color.WHITE);
		r2.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
		r2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		suppanel.add(r2);
		
		r3 = new JRadioButton("Others");
		r3.setBounds(685,523,100,30);
		r3.setOpaque(false);
		r3.setFocusable(false);
		r3.setForeground(Color.WHITE);
		r3.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,15));
		r3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		suppanel.add(r3);


		//button grouping
		
		ButtonGroup bGroup = new ButtonGroup();
		bGroup.add(r1);
		bGroup.add(r2);
		bGroup.add(r3);




       //for sing in button
      regbtn = new JButton("REGISTER");
      regbtn.setBounds(530,558,120,50);
      regbtn.setContentAreaFilled(false);
      regbtn.setForeground(Color.WHITE);
      regbtn.setBorder(new LineBorder( btncolor, 0));
      regbtn.setFocusable(false);
      regbtn.setFont(new Font("Helvetica", Font.BOLD, 19));
      regbtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      regbtn.addMouseListener(this);
      regbtn.addActionListener(this);
      suppanel.add(regbtn);


     //for sing in button
      adminbtn = new JButton("USER");
      adminbtn.setBounds(930,67,120,50);
      adminbtn.setContentAreaFilled(false);
      adminbtn.setForeground(Color.WHITE);
      adminbtn.setBorder(new LineBorder( btncolor, 0));
      adminbtn.setFocusable(false);
      adminbtn.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 26));
      adminbtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      adminbtn.addActionListener(this);
      suppanel.add(adminbtn);




        //for bottom text 
        bottomTxt = new JLabel("Already Have An Account?");
        bottomTxt.setBounds(450,630,190,20);
        bottomTxt.setForeground(Color.WHITE);
        bottomTxt.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
        suppanel.add(bottomTxt);

        //for singup button
        bottomBtn = new JButton("Sign In Now.");
        bottomBtn.setBounds(620,630,140,20);
        bottomBtn.setFocusable(false);
        bottomBtn.setContentAreaFilled(false);
        bottomBtn.setBorderPainted(false);
        bottomBtn.setForeground(Color.WHITE);
        bottomBtn.setFont(new Font("Arial Rounded MT Bold",Font.PLAIN,14));
        bottomBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bottomBtn.addActionListener(this);
        suppanel.add(bottomBtn);










     //for side image
    backgroundimg = new ImageIcon("Image/SingupUser.png");
    backgroundimglb = new JLabel(backgroundimg);
    backgroundimglb.setBounds(0, 0, 1170, 730);
    suppanel.add(backgroundimglb);



    // Add panel to frame
    this.add(suppanel);
}





       //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
    if(me.getSource()==regbtn)
    {
        regbtn.setForeground(forground);
    }

   else if(me.getSource()==bottomBtn)
    {
        bottomBtn.setForeground(forground);
    }




}
public void mouseExited(MouseEvent me)
{  
    if(me.getSource()== regbtn)
    {
         regbtn.setForeground(Color.WHITE);
    }
    
   else if(me.getSource()==bottomBtn)
    {
        bottomBtn.setForeground(btncolor);
    }

}




//for mouse click action 

public void actionPerformed(ActionEvent ae)

{

	String gender = "";
				if (r1.isSelected()) {
					gender = "Male";
				} else if (r2.isSelected()) {
					gender = "Female";
				} else if (r3.isSelected()) {
					gender = "Others";
				}

		String s1=fullname.getText();
		String s2=email.getText();
		String s3=username.getText();
		String s4=passTf.getText();
		String s5=phone.getText();

		



 if(ae.getSource() == regbtn) {
    if(s1.isEmpty() || s2.isEmpty() || s4.isEmpty() || gender.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please fill out all the information");
    } else {
        if (s4.length() < 6 || s4.length() > 18) {
            JOptionPane.showMessageDialog(null, "Password must be within 6 - 18 characters");
            return;
        } 


        else { 

        Account acc=new Account(s3,s4,s2,s5);
        acc.addAccount();

        JOptionPane.showMessageDialog(this,"Sucessfully registered");
        Singin sin =new Singin();
        sin.setVisible(true);
        this.setVisible(false);
        }
    }
}




 if (ae.getSource() == bottomBtn) {
            Singin sin = new Singin();
            sin.setVisible(true);
            this.setVisible(false);
        }


}













}