package Frames;
import Classes.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;
import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.lang.*;
import javax.swing.border.*;


public class UserDataTable extends JFrame implements MouseListener,ActionListener 
{
    private JPanel panel,panel2,panel3;
    private JButton btn1,btn2,btn3,btn4,header,back;   
    private ImageIcon img;
    private Color c1,c2,c3,btncolor;
    private JScrollPane scroll;
    private JTable table;
    private DefaultTableModel model;
    private Font f1;
    private String file;
    private String[] column = { "User Name", "Password", "Email", "Phone" };
    private String[] rows = new String[5];
    
    public UserDataTable()
    {
        super ("ADMIN PANEL FOR USER");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     file = ".\\Datas\\UserData.txt";
        
        f1 = new Font("Helvetica", Font.PLAIN, 14);
        c1=new Color(27,32,108);
        c2 = new Color (207,207,207);
        c3 = new Color (34,18,58);
        btncolor =new Color(167,0,250);
        
        
        
        panel = new JPanel ();
        panel.setLayout (null);
        panel.setBounds (0, 0, 1180, 75);
        panel.setBackground (c3);

        
        panel2 = new JPanel ();
        panel2.setLayout (null);
        panel2.setBounds (0, 75,1180 , 750);
        panel2.setBackground (c1);
        
        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(column);
        table.setModel(model);
        table.setSelectionBackground(Color.decode("#8AC5FF"));
        table.setBackground(c1);
        table.setFont(f1);
        table.setRowHeight(70);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(0).setPreferredWidth(270);
        table.getColumnModel().getColumn(1).setPreferredWidth(270);
        table.getColumnModel().getColumn(2).setPreferredWidth(270);
        table.getColumnModel().getColumn(3).setPreferredWidth(270);
        Border btb = BorderFactory.createLineBorder(Color.BLACK, 1);
        table.setBorder(btb);

        
        
        scroll = new JScrollPane(table);
        scroll.setBounds(60, 76, 1060, 500); 
        panel2.add(scroll);
        table.setBackground(c2);
        
        String file = ".\\Datas\\UserData.txt";
        

        // To input data in the table
        try 
        {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) 
            {
                String[] fields = line.split("\t"); // Split the line using tab as the delimiter
                if (fields.length == 4) 
                {
                  // Add the fields to the table
                  model.addRow(fields);
                }
            }
             reader.close();
        }
        catch (IOException ex) 
        {
            ex.printStackTrace(); // Print the stack trace if an error occurs
        }
      

      //FOR HEADER

            //for sing in button
      header = new JButton("User Management");
      header.setBounds(480,15,220,50);
      header.setContentAreaFilled(false);
      header.setForeground(Color.WHITE);
      header.setBorder(new LineBorder( btncolor, 3));
      header.setFocusable(false);
      header.setFont(new Font("Helvetica", Font.BOLD, 19));
      header.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      header.addMouseListener(this);
      header.addActionListener(this);
      panel.add(header);  
        
         // Add delete button
      btn1 = new JButton("DELETE");
      btn1.setBounds(120, 620, 150, 50);
      btn1.setBackground(btncolor);
      btn1.setForeground(Color.WHITE);
      btn1.setBorderPainted(false);
      btn1.setFocusable(false);
      btn1.setFont(new Font("Helvetica", Font.PLAIN, 14));
      btn1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      btn1.addMouseListener(this);
      btn1.addActionListener(this);
      panel2.add(btn1);
        
        // Add update button

      btn4 = new JButton("ADD USER");
      btn4.setBounds(365, 620, 150, 50);
      btn4.setBackground(btncolor);
      btn4.setForeground(Color.WHITE);
      btn4.setBorderPainted(false);
      btn4.setFocusable(false);
      btn4.setFont(new Font("Helvetica", Font.PLAIN, 14));
      btn4.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      btn4.addMouseListener(this);
      btn4.addActionListener(this);
      panel2.add(btn4);

        

//for add user button

      btn2 = new JButton("UPDATE");
      btn2.setBounds(610, 620, 150, 50);
      btn2.setBackground(btncolor);
      btn2.setForeground(Color.WHITE);
      btn2.setBorderPainted(false);
      btn2.setFocusable(false);
      btn2.setFont(new Font("Helvetica", Font.PLAIN, 14));
      btn2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      btn2.addMouseListener(this);
      btn2.addActionListener(this);
      panel2.add(btn2);

        


//for Log out 

      btn3 = new JButton("LOG OUT");
      btn3.setBounds(855, 620, 150, 50);
      btn3.setBackground(btncolor);
      btn3.setForeground(Color.WHITE);
      btn3.setBorderPainted(false);
      btn3.setFocusable(false);
      btn3.setFont(new Font("Helvetica", Font.PLAIN, 14));
      btn3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      btn3.addMouseListener(this);
      btn3.addActionListener(this);
      panel2.add(btn3);



      back = new JButton("BACK");
      back.setBounds(50, 18, 100, 30);
      back.setBackground(btncolor);
      back.setForeground(Color.WHITE);
      back.setBorderPainted(false);
      back.setFocusable(false);
      back.setFont(new Font("Helvetica", Font.PLAIN, 12));
      back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
      back.addMouseListener(this);
      back.addActionListener(this);
      panel.add(back);
        
        

        
        this.add(panel);
        this.add(panel2);

        this.setVisible(true);
        this.setSize (1180,750);
        this.setLocationRelativeTo(null);
    }




           //for mouse action carsore
    public void mouseClicked(MouseEvent me){}
    public void mousePressed(MouseEvent me){}
    public void mouseReleased(MouseEvent me){}

public void mouseEntered(MouseEvent me)
{
    if(me.getSource()==btn1)
    {
        btn1.setBackground(Color.RED);
        btn1.setForeground(Color.WHITE);
    }

    else if(me.getSource()==btn2)
    {
        btn2.setBackground(Color.BLUE);
        btn2.setForeground(Color.WHITE);
    }

       else if(me.getSource()==btn3)
    {
        btn3.setBackground(Color.RED);
        btn3.setForeground(Color.WHITE);
    }

   else if(me.getSource()==btn4)
    {
        btn4.setBackground(Color.BLUE);
        btn4.setForeground(Color.WHITE);
    }

     else if(me.getSource()==back)
    {
        back.setBackground(Color.BLUE);
        back.setForeground(Color.WHITE);
    }



}
public void mouseExited(MouseEvent me)
{  
    if(me.getSource()== btn1)
    {
         btn1.setBackground(btncolor);
         btn1.setForeground(Color.WHITE);
    }

    else  if(me.getSource()== btn2)
    {
         btn2.setBackground(btncolor);
         btn2.setForeground(Color.WHITE);
    }

      else  if(me.getSource()== btn3)
    {
         btn3.setBackground(btncolor);
         btn3.setForeground(Color.WHITE);
    }

      else  if(me.getSource()== btn4)
    {
         btn4.setBackground(btncolor);
         btn4.setForeground(Color.WHITE);
    }

         else  if(me.getSource()== back)
    {
         back.setBackground(btncolor);
         back.setForeground(Color.WHITE);
    }


}




//for mouse click action 

public void actionPerformed(ActionEvent ae)

{
   
  if(ae.getSource()==btn1)
    {
        
// Get the selected row index
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) 
                { // If a row is selected
                    // Remove the selected row from the table
                    model.removeRow(selectedRow);
                
                    try 
                    {
                        Files.write(Paths.get(file), "".getBytes());
                        BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
                        for (int i = 0; i < model.getRowCount(); i++) {
                            for (int j = 0; j < model.getColumnCount(); j++) {
                                writer.write((String) model.getValueAt(i, j));
                                if (j < model.getColumnCount() - 1) {
                                    writer.write("\t");
                                }
                            }
                            writer.newLine();
                        }
                        writer.close();
                    } 
                        catch (IOException ex) 
                    {
                        ex.printStackTrace();
                    }
                }
                else 
                {
                    JOptionPane.showMessageDialog(null, "Please select a row to delete!");
                }


    }

if(ae.getSource()==btn2)

{
  // Get the selected row index
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) { // If a row is selected
                    // Display a dialog or form to edit the information for that row
                    String username = (String) model.getValueAt(selectedRow, 0);
                    String password = (String) model.getValueAt(selectedRow, 1);
                    String email = (String) model.getValueAt(selectedRow, 2);
                    String phone = (String) model.getValueAt(selectedRow, 3);

                    // Create a dialog or form to edit user information
                    // For example:
                    JTextField usernameField = new JTextField(username);
                    JTextField passwordField = new JTextField(password);
                    JTextField emailField = new JTextField(email);
                    JTextField phoneField = new JTextField(phone);

                    JPanel panel = new JPanel(new GridLayout(4, 2));
                    panel.add(new JLabel("Username:"));
                    panel.add(usernameField);
                    panel.add(new JLabel("Password:"));
                    panel.add(passwordField);
                    panel.add(new JLabel("Email:"));
                    panel.add(emailField);
                    panel.add(new JLabel("Phone:"));
                    panel.add(phoneField);

                    int result = JOptionPane.showConfirmDialog(null, panel, "Update User Information",
                            JOptionPane.OK_CANCEL_OPTION);
                    if (result == JOptionPane.OK_OPTION) {
                        // Update the information in the table
                        model.setValueAt(usernameField.getText(), selectedRow, 0);
                        model.setValueAt(passwordField.getText(), selectedRow, 1);
                        model.setValueAt(emailField.getText(), selectedRow, 2);
                        model.setValueAt(phoneField.getText(), selectedRow, 3);

                        // Save the updated information to file if necessary
                        // You may need to write code here to save the updated information to a file
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Select a row to update!");
                }


}

if(ae.getSource()==btn4)
{


                SingupAdmin sup = new SingupAdmin ();
                sup.setVisible (true);
                setVisible (false);

}

if(ae.getSource()==btn3)
{
      GetStart s1 = new GetStart ();
                s1.setVisible (true);
                setVisible (false);
}


if(ae.getSource()==back)
{
      AdminDashbord s1 = new AdminDashbord ();
                s1.setVisible (true);
                setVisible (false);
}



}







}
