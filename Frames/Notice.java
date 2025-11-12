package Frames;
import Classes.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Notice extends JFrame {
    JTextField noticeTextField;
    JButton addButton;
    JTextArea noticeTextArea;

    private static final String FILE_NAME = "./Datas/notices.txt"; // Define the file name

    public Notice() { 
        
        setTitle("Admin Panel");
        setSize(500, 400);
        this.setLocation(570, 230);
        

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        noticeTextField = new JTextField();
        addButton = new JButton("Add Notice");
        noticeTextArea = new JTextArea();
        noticeTextArea.setEditable(false);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String notice = noticeTextField.getText();
                if (!notice.isEmpty()) {
                    noticeTextArea.append(notice + "\n");
                    saveNoticeToFile(notice); // Save notice to file
                    noticeTextField.setText("");
                }
            }
        });

        panel.add(noticeTextField, BorderLayout.NORTH);
        panel.add(new JScrollPane(noticeTextArea), BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.SOUTH);

        add(panel);
    }

    // Method to save notice to a text file
    private void saveNoticeToFile(String notice) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(notice);
            writer.newLine();
        } catch (IOException ex) {
            ex.printStackTrace();
            // Handle the exception 
        }
    }
}
