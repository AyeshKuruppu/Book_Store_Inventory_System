package Store;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUp2 extends JFrame implements ActionListener {

    JButton submitButton,clearButton,exitButton,previousButton;
    JTextField phoneNoTextField,nearCityTextField,emailTextField,regDateTextField;
    JDateChooser dateChooser;

    String formNo;

    SignUp2(String formNo){

        this.formNo = formNo;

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

        JLabel title1 = new JLabel("Page 2 : Personal Details");
        title1.setBounds(30,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.BOLD,30));
        title1.setForeground(Color.CYAN);
        lg_image.add(title1);

        JLabel phoneNo= new JLabel("Phone No");
        phoneNo.setBounds(120,140,450,40);
        phoneNo.setFont(new Font("Times New Roman",Font.BOLD,25));
        phoneNo.setForeground(Color.YELLOW);
        lg_image.add(phoneNo);

        phoneNoTextField = new JTextField();
        phoneNoTextField.setBounds(300,140,500,40);
        phoneNoTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        phoneNoTextField.setForeground(Color.BLACK);
        phoneNoTextField.setBackground(Color.GRAY);
        lg_image.add(phoneNoTextField);

        JLabel nearCity = new JLabel("Near City");
        nearCity.setBounds(120,200,450,40);
        nearCity.setFont(new Font("Times New Roman",Font.BOLD,25));
        nearCity.setForeground(Color.YELLOW);
        lg_image.add(nearCity);

        nearCityTextField = new JTextField();
        nearCityTextField.setBounds(300,200,500,40);
        nearCityTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        nearCityTextField.setForeground(Color.BLACK);
        nearCityTextField.setBackground(Color.GRAY);
        lg_image.add(nearCityTextField);

        JLabel registerDate = new JLabel("Register Date");
        registerDate.setBounds(120,260,450,40);
        registerDate.setFont(new Font("Times New Roman",Font.BOLD,25));
        registerDate.setForeground(Color.YELLOW);
        lg_image.add(registerDate);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,260,500,40);
        dateChooser.setFont(new Font("Times New Roman",Font.BOLD,20));
        dateChooser.setForeground(Color.BLACK);
        dateChooser.setBackground(Color.GRAY);
        lg_image.add(dateChooser);

        JLabel email = new JLabel("Email");
        email.setBounds(120,320,450,40);
        email.setFont(new Font("Times New Roman",Font.BOLD,25));
        email.setForeground(Color.YELLOW);
        lg_image.add(email);

        emailTextField = new JTextField();
        emailTextField.setBounds(300,320,500,40);
        emailTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        emailTextField.setForeground(Color.BLACK);
        emailTextField.setBackground(Color.GRAY);
        lg_image.add(emailTextField);

        submitButton = new JButton("SUBMIT");
        submitButton.setBounds(40,450,160,50);
        submitButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        submitButton.setForeground(Color.WHITE);
        submitButton.setBackground(Color.RED);
        submitButton.addActionListener(this);
        lg_image.add(submitButton);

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

        previousButton = new JButton("PREVIOUS");
        previousButton.setBounds(700,450,160,50);
        previousButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        previousButton.setForeground(Color.WHITE);
        previousButton.setBackground(Color.black);
        previousButton.addActionListener(this);
        lg_image.add(previousButton);

        setTitle("Sign UP - Book Store");
        setLayout(null);
        setSize(900,600);
        setLocation(400,100);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String phoneNo = phoneNoTextField.getText();
        String nearCity = nearCityTextField.getText();
        String regDate = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String email = emailTextField.getText();

        if(e.getSource() == submitButton){
            try{
                if(phoneNo.equals("") || nearCity.equals("") || regDate.equals("") || email.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter All Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "INSERT INTO personaldetails2 (formNo, phoneNo, nearCity, regDate, email) VALUES ("
                            + formNo + ", "
                            + "'" + phoneNo + "', "
                            + "'" + nearCity + "', "
                            + "'" + regDate + "', "
                            + "'" + email + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Successfully Added to the database");

                    setVisible(false);
                    new login().setVisible(true);

                    JOptionPane.showMessageDialog(null,"Please Approve Your card \n Your Form Number is " + formNo);
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }

        }else if(e.getSource() == clearButton){
            phoneNoTextField.setText(null);
            nearCityTextField.setText(null);
            dateChooser.setDate(null);
            emailTextField.setText(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new SignUp1().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignUp2("");
    }
}
