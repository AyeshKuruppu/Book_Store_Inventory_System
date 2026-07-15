package Store;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp1 extends JFrame implements ActionListener {

    long random;

    JTextField nameTextField,addressTextField;
    JRadioButton maleRadioButton,femaleRadioButton;
    JDateChooser dateChooser;
    JButton nextButton,clearButton,exitButton,previousButton;

    SignUp1(){

        Random rand = new Random();
        random = Math.abs(rand.nextLong()) % 9000L+1000L;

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

        JLabel formNo = new JLabel("Form No : " + random);
        formNo.setBounds(630,80,550,40);
        formNo.setFont(new Font("Times New Roman",Font.BOLD,30));
        formNo.setForeground(Color.CYAN);
        lg_image.add(formNo);

        JLabel title1 = new JLabel("Page 1 : Personal Details");
        title1.setBounds(30,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.BOLD,30));
        title1.setForeground(Color.CYAN);
        lg_image.add(title1);

        JLabel name= new JLabel("Person Name");
        name.setBounds(120,140,450,40);
        name.setFont(new Font("Times New Roman",Font.BOLD,25));
        name.setForeground(Color.YELLOW);
        lg_image.add(name);

        nameTextField = new JTextField();
        nameTextField.setBounds(300,140,500,40);
        nameTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        nameTextField.setForeground(Color.BLACK);
        nameTextField.setBackground(Color.GRAY);
        lg_image.add(nameTextField);

        JLabel address = new JLabel("Address");
        address.setBounds(120,200,450,40);
        address.setFont(new Font("Times New Roman",Font.BOLD,25));
        address.setForeground(Color.YELLOW);
        lg_image.add(address);

        addressTextField = new JTextField();
        addressTextField.setBounds(300,200,500,40);
        addressTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        addressTextField.setForeground(Color.BLACK);
        addressTextField.setBackground(Color.GRAY);
        lg_image.add(addressTextField);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(120,260,450,40);
        dob.setFont(new Font("Times New Roman",Font.BOLD,25));
        dob.setForeground(Color.YELLOW);
        lg_image.add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,260,500,40);
        dateChooser.setFont(new Font("Times New Roman",Font.BOLD,20));
        dateChooser.setForeground(Color.BLACK);
        dateChooser.setBackground(Color.GRAY);
        lg_image.add(dateChooser);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(120,320,450,40);
        gender.setFont(new Font("Times New Roman",Font.BOLD,25));
        gender.setForeground(Color.YELLOW);
        lg_image.add(gender);

        maleRadioButton = new JRadioButton("Male");
        maleRadioButton.setBounds(300,320,150,40);
        maleRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        maleRadioButton.setForeground(Color.BLACK);
        maleRadioButton.setBackground(Color.GRAY);
        //maleRadioButton.setOpaque(false);
        lg_image.add(maleRadioButton);

        femaleRadioButton = new JRadioButton("Female");
        femaleRadioButton.setBounds(650,320,150,40);
        femaleRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        femaleRadioButton.setForeground(Color.BLACK);
        femaleRadioButton.setBackground(Color.GRAY);
        //femaleRadioButton.setOpaque(false);
        lg_image.add(femaleRadioButton);

        ButtonGroup buttongroup = new ButtonGroup();
        buttongroup.add(maleRadioButton);
        buttongroup.add(femaleRadioButton);

        nextButton = new JButton("NEXT");
        nextButton.setBounds(50,450,100,50);
        nextButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        nextButton.setForeground(Color.WHITE);
        nextButton.setBackground(Color.RED);
        nextButton.addActionListener(this);
        lg_image.add(nextButton);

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

        String formNo = " " + random;
        String personName = nameTextField.getText();
        String address = addressTextField.getText();
        String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null;

        if(maleRadioButton.isSelected()){
            gender = "male";
        }else if(femaleRadioButton.isSelected()){
            gender = "female";
        }

        if(e.getSource() == nextButton){

            try{
                if(personName.equals("") || address.equals("") || dob.equals("") || gender.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter All Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "insert into personaldetails1 (formNo,personName,address,dob,gender) values("
                            + "'" + formNo + "',"
                            + "'" + personName + "',"
                            + "'" + address + "',"
                            + "'" + dob + "',"
                            + "'" + gender + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Successfully Added To The Database");

                    setVisible(false);
                    new SignUp2(formNo).setVisible(true);
                }
            }catch(Exception ex){
                System.out.println(e);
            }

        }else if(e.getSource() == clearButton){
            nameTextField.setText(null);
            addressTextField.setText(null);
            dateChooser.setDate(null);
            maleRadioButton.setSelected(false);
            femaleRadioButton.setSelected(false);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignUp1();
    }
}
