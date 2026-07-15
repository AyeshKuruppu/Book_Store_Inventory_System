package Store;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JTextField userNameTextField,passwordTextField;
    JButton loginButton,clearButton,exitButton,signUPButton,adminButton,approveButton;

    login(){

        ImageIcon lb1_image = new ImageIcon(ClassLoader.getSystemResource("images/lg.jpeg"));
        Image lb2_image = lb1_image.getImage().getScaledInstance(900,600, Image.SCALE_DEFAULT);
        ImageIcon lb3_image = new ImageIcon(lb2_image);

        JLabel lg_image = new JLabel(lb3_image);
        lg_image.setBounds(0,0,900,600);
        add(lg_image);

        JLabel title = new JLabel("BOOK STORE MANAGEMENT SYSTEM");
        title.setBounds(170,30,600,40);
        title.setFont(new Font("Times New Roman",Font.BOLD,30));
        title.setForeground(Color.green);
        lg_image.add(title);

        JLabel userNameLabel= new JLabel("USERNAME");
        userNameLabel.setBounds(180,170,450,40);
        userNameLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        userNameLabel.setForeground(Color.YELLOW);
        lg_image.add(userNameLabel);

        userNameTextField = new JTextField();
        userNameTextField.setBounds(400,170,250,40);
        userNameTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        userNameTextField.setForeground(Color.BLACK);
        userNameTextField.setBackground(Color.GRAY);
        lg_image.add(userNameTextField);

        JLabel passwordLabel = new JLabel("PASSWORD");
        passwordLabel.setBounds(180,270,450,40);
        passwordLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        passwordLabel.setForeground(Color.YELLOW);
        lg_image.add(passwordLabel);

        passwordTextField = new JPasswordField();
        passwordTextField.setBounds(400,270,250,40);
        passwordTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        passwordTextField.setForeground(Color.BLACK);
        passwordTextField.setBackground(Color.GRAY);
        lg_image.add(passwordTextField);

        loginButton = new JButton("LOGIN");
        loginButton.setBounds(50,450,100,50);
        loginButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(Color.RED);
        loginButton.addActionListener(this);
        lg_image.add(loginButton);

        clearButton = new JButton("CLEAR");
        clearButton.setBounds(250,450,120,50);
        clearButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        clearButton.setForeground(Color.WHITE);
        clearButton.setBackground(Color.BLUE);
        clearButton.addActionListener(this);
        lg_image.add(clearButton);

        exitButton = new JButton("EXIT");
        exitButton.setBounds(470,450,120,50);
        exitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(56,123,21));
        exitButton.addActionListener(this);
        lg_image.add(exitButton);

        signUPButton = new JButton("SIGN UP");
        signUPButton.setBounds(700,450,160,50);
        signUPButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        signUPButton.setForeground(Color.WHITE);
        signUPButton.setBackground(Color.black);
        signUPButton.addActionListener(this);
        lg_image.add(signUPButton);

        adminButton = new JButton("ADMIN");
        adminButton.setBounds(700,100,160,50);
        adminButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        adminButton.setForeground(Color.WHITE);
        adminButton.setBackground(Color.DARK_GRAY);
        adminButton.addActionListener(this);
        lg_image.add(adminButton);

        approveButton = new JButton("APPROVE");
        approveButton.setBounds(50,100,160,50);
        approveButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        approveButton.setForeground(Color.WHITE);
        approveButton.setBackground(new Color(0,120,0));
        approveButton.addActionListener(this);
        lg_image.add(approveButton);

        setTitle("Login - Book Store");
        setLayout(null);
        setSize(900,600);
        setLocation(400,100);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String username = userNameTextField.getText();
        String password = passwordTextField.getText();

        if(e.getSource() == loginButton){
            if(username.equals("") || password.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter fields to login");
            }else{
                Conn conn = new Conn();
                String query = "select * from personcarddetails where username = '"+username+"' and password = '"+password+"'";

                try{
                    ResultSet rs = conn.s.executeQuery(query);
                    while(rs.next()){
                        setVisible(false);
                        new CustomerAdmin(username,password).setVisible(true);
                        JOptionPane.showMessageDialog(null,"Successfully Login");
                    }
                }catch(Exception ex){
                    System.out.println(e);
                }
            }

        }else if(e.getSource() == clearButton){
            userNameTextField.setText(null);
            passwordTextField.setText(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == signUPButton){
            setVisible(false);
            new SignUp1().setVisible(true);

        }else if(e.getSource() == approveButton){
            setVisible(false);
            new CardApprove().setVisible(true);

        }else if(e.getSource() == adminButton){
            String adminPassword = JOptionPane.showInputDialog(null,"Please Enter Admin Password");

            if(adminPassword.equals("admin")){
                setVisible(false);
                new Admin(username,password).setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null,"Invalid Admin Password");
            }
        }
    }

    public static void main(String[] args) {
        new login();
    }
}
