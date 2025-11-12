package Classes;
import Frames.*;
import java.lang.*;
import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



public class Account
{
    private String username;
    private String userpass;
    private String email;
    private String number;
    
    File file;
    FileWriter fwrite;
    
    Scanner sc;
    
    public Account()
    {
        this.username="";
    }
    
    public Account(String username,String userpass,String email,String number )
    {
        this.username=username;
        this.userpass=userpass;
        this.email=email;
        this.number=number;
    }
    public Account(String username,String userpass)//username=s1,userpass=s2
    {
        this.username=username;
        this.userpass=userpass;
    }


    //for set function
    
    public void setUserName(String username)
    {
        this.username=username;
    }
    
    public void setUserpass(String userpass)
    {
        this.userpass=userpass;
    }
    

    //for get function
    public String getUserName()
    {
        return username;
    }
    
    public String getUserpass()
    {
        return userpass;
    }

    public String getEmail()
    {
        return email;
    }

      public String getNumber()
    {
        return number;
    }




    // for Account
    
    public void addAccount()
    {
        
        
        try
        {
            file=new File(".\\Datas\\UserData.txt");
            file.createNewFile();
            
            fwrite=new FileWriter(file,true);
            
            fwrite.write(getUserName()+"\t");
            fwrite.write(getUserpass()+"\t");
            fwrite.write (getEmail() + "\t");
            fwrite.write (getNumber() + "\n");
            
            fwrite.flush();
            fwrite.close();
            
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
    }
    
    public boolean checkAccount(String username,String userpass)
    {
        boolean flag=false;
        file=new File(".\\Datas\\UserData.txt");
        try
        {
            
            
            sc=new Scanner(file);
            
            while(sc.hasNextLine())
            {
                String line=sc.nextLine();
                String[] value=line.split("\t");
                if(value[0].equals(username)&&value[1].equals(userpass))
                {
                    flag=true;
                }
            }
            
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
        
        return flag;
    }



     public boolean deleteAccount(String username, String userpass) {
        boolean flag = false;
        File inputFile = new File(".\\Datas\\UserData.txt");
        File tempFile = new File(".\\Datas\\TempUserData.txt");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            
            String lineToRemove = username + "\t" + userpass;
            String currentLine;
            
            while ((currentLine = reader.readLine()) != null) {
                // trim newline when comparing with lineToRemove
                String trimmedLine = currentLine.trim();
                if (trimmedLine.equals(lineToRemove)) {
                    flag = true;
                    continue;
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        
        // Rename the temporary file to the original file name
        if (flag) {
            if (!inputFile.delete()) {
                System.out.println("Could not delete file");
                return false;
            }
            if (!tempFile.renameTo(inputFile)) {
                System.out.println("Could not rename file");
                return false;
            }
        }
        
        return flag;
    }



        public boolean updatePassword(String username, String oldPassword, String newPassword) {
        boolean flag = false;
        File inputFile = new File(".\\Datas\\UserData.txt");
        File tempFile = new File(".\\Datas\\TempUserData.txt");
        
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            
            String lineToReplace = username + "\t" + oldPassword;
            String newLine = username + "\t" + newPassword;
            String currentLine;
            
            while ((currentLine = reader.readLine()) != null) {
                // trim newline when comparing with lineToReplace
                String trimmedLine = currentLine.trim();
                if (trimmedLine.equals(lineToReplace)) {
                    flag = true;
                    writer.write(newLine + System.getProperty("line.separator"));
                } else {
                    writer.write(currentLine + System.getProperty("line.separator"));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        // Rename the temporary file to the original file name
        if (flag) {
            if (!inputFile.delete()) {
                System.out.println("Could not delete file");
                return false;
            }
            if (!tempFile.renameTo(inputFile)) {
                System.out.println("Could not rename file");
                return false;
            }
        }
        
        return flag;
    }

    public List<String> getUsernamesFromFile() {
        List<String> usernames = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(".\\Datas\\UserData.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split("\t");
                if (values.length >= 1) {
                    usernames.add(values[0]); // Add username to the list
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return usernames;
    }

    
    
} 