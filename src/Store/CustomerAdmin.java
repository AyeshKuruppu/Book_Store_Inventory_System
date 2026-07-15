package Store;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerAdmin extends JFrame implements ActionListener {

    JButton backButton,pinChangeButton,bookDetailsButton;

    String username;
    String password;

    CustomerAdmin(String username,String password){

        this.username = username;
        this.password = password;

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpeg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("BOOK STORE MANAGEMENT SYSTEM");
        title.setBounds(170,30,600,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,30));
        title.setForeground(Color.GREEN);
        lg_image.add(title);

        bookDetailsButton = new JButton("Book Details");
        bookDetailsButton.setBounds(70,200,300,50);
        bookDetailsButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        bookDetailsButton.setForeground(Color.WHITE);
        bookDetailsButton.setBackground(Color.BLACK);
        bookDetailsButton.addActionListener(this);
        lg_image.add(bookDetailsButton);

        pinChangeButton = new JButton("PIN change");
        pinChangeButton.setBounds(550,200,300,50);
        pinChangeButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        pinChangeButton.setForeground(Color.WHITE);
        pinChangeButton.setBackground(Color.black);
        pinChangeButton.addActionListener(this);
        lg_image.add(pinChangeButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,470,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.RED);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("Card Approve - Book Store");
        setLayout(null);
        setSize(900,600);
        setLocation(400,100);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == pinChangeButton){
            setVisible(false);
            new Pinchange(username,password).setVisible(true);

        }else if(e.getSource() == bookDetailsButton){
            setVisible(false);
            new CustomerBookDetails(username,password).setVisible(true);

        }else if(e.getSource() == backButton){
            setVisible(false);
            new login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new CustomerAdmin("","");
    }
}
