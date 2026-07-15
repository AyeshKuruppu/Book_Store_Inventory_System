package Store;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Admin extends JFrame implements ActionListener {

    JButton customerDetailsButton,bookDetailsButton,bookRegistrationButton,
            bookIRButton,TransactionButton,backButton,pinChangeButton;

    String username;
    String password;

    Admin(String username,String password){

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

        customerDetailsButton = new JButton("Customer Details");
        customerDetailsButton.setBounds(70,150,300,50);
        customerDetailsButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        customerDetailsButton.setForeground(Color.WHITE);
        customerDetailsButton.setBackground(Color.BLACK);
        customerDetailsButton.addActionListener(this);
        lg_image.add(customerDetailsButton);

        bookRegistrationButton = new JButton("Book Registration");
        bookRegistrationButton.setBounds(550,150,300,50);
        bookRegistrationButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        bookRegistrationButton.setForeground(Color.WHITE);
        bookRegistrationButton.setBackground(Color.black);
        bookRegistrationButton.addActionListener(this);
        lg_image.add(bookRegistrationButton);

        bookDetailsButton = new JButton("Book Details");
        bookDetailsButton.setBounds(300,270,300,50);
        bookDetailsButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        bookDetailsButton.setForeground(Color.WHITE);
        bookDetailsButton.setBackground(Color.BLACK);
        bookDetailsButton.addActionListener(this);
        lg_image.add(bookDetailsButton);

        bookIRButton = new JButton("Book Issue / Return");
        bookIRButton.setBounds(70,370,300,50);
        bookIRButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        bookIRButton.setForeground(Color.WHITE);
        bookIRButton.setBackground(Color.BLACK);
        bookIRButton.addActionListener(this);
        lg_image.add(bookIRButton);

        TransactionButton = new JButton("Transaction History");
        TransactionButton.setBounds(550,370,300,50);
        TransactionButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        TransactionButton.setForeground(Color.WHITE);
        TransactionButton.setBackground(Color.black);
        TransactionButton.addActionListener(this);
        lg_image.add(TransactionButton);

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

        if(e.getSource() == bookRegistrationButton){
            setVisible(false);
            new BookRegistration(username,password).setVisible(true);

        }else if(e.getSource() == bookIRButton){
            setVisible(false);
            new BookIssueReturn(username,password).setVisible(true);

        }else if(e.getSource() == backButton){
            setVisible(false);
            new login().setVisible(true);

        }else if(e.getSource() == bookDetailsButton){
            setVisible(false);
            new BookDetails(username,password).setVisible(true);

        }else if(e.getSource() == customerDetailsButton){
            setVisible(false);
            new CustomerDetails(username,password).setVisible(true);

        }if(e.getSource() == TransactionButton){
            setVisible(false);
            new TransAction(username,password).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Admin("","");
    }
}
