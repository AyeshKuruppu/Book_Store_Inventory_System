package Store;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class BookRegistration extends JFrame implements ActionListener {

    long random;
    JTextField nameTextField,authorTextField;
    JDateChooser dateChooser;
    JButton registerButton,clearButton,exitButton,previousButton;

    String username;
    String password;

    BookRegistration(String username,String password){

        this.username = username;
        this.password = password;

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

        JLabel formNo = new JLabel("Book ID : " + random);
        formNo.setBounds(630,80,550,40);
        formNo.setFont(new Font("Times New Roman",Font.BOLD,30));
        formNo.setForeground(Color.CYAN);
        lg_image.add(formNo);

        JLabel title1 = new JLabel("Page 1 : Book Details");
        title1.setBounds(30,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.BOLD,30));
        title1.setForeground(Color.CYAN);
        lg_image.add(title1);

        JLabel name= new JLabel("Book Name");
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

        JLabel pbDate = new JLabel("Publish Date");
        pbDate.setBounds(120,200,450,40);
        pbDate.setFont(new Font("Times New Roman",Font.BOLD,25));
        pbDate.setForeground(Color.YELLOW);
        lg_image.add(pbDate);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,200,500,40);
        dateChooser.setFont(new Font("Times New Roman",Font.BOLD,20));
        dateChooser.setForeground(Color.BLACK);
        dateChooser.setBackground(Color.GRAY);
        lg_image.add(dateChooser);

        JLabel author = new JLabel("Author");
        author.setBounds(120,260,450,40);
        author.setFont(new Font("Times New Roman",Font.BOLD,25));
        author.setForeground(Color.YELLOW);
        lg_image.add(author);

        authorTextField = new JTextField();
        authorTextField.setBounds(300,260,500,40);
        authorTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        authorTextField.setForeground(Color.BLACK);
        authorTextField.setBackground(Color.GRAY);
        lg_image.add(authorTextField);

        JLabel date = new JLabel("Register Date");
        date.setBounds(120,320,450,40);
        date.setFont(new Font("Times New Roman",Font.BOLD,25));
        date.setForeground(Color.YELLOW);
        lg_image.add(date);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300,320,500,40);
        dateChooser.setFont(new Font("Times New Roman",Font.BOLD,20));
        dateChooser.setForeground(Color.BLACK);
        dateChooser.setBackground(Color.GRAY);
        lg_image.add(dateChooser);

        registerButton = new JButton("Register");
        registerButton.setBounds(50,450,160,50);
        registerButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBackground(Color.RED);
        registerButton.addActionListener(this);
        lg_image.add(registerButton);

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

        String bookID = " " + random;
        String bookName = nameTextField.getText();
        String publishDate = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String author = authorTextField.getText();
        String registerDate = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();

        if(e.getSource() == registerButton){
            try{
                if(bookName.equals("") || publishDate.equals("") || author.equals("") || registerDate.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter All Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "insert into book (bookID,title,publishDate,author,regDate) values("
                            + "'" + bookID + "',"
                            + "'" + bookName + "',"
                            + "'" + publishDate + "',"
                            + "'" + author + "',"
                            + "'" + registerDate + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Book Registered Successfully");

                    setVisible(false);
                    new Admin(username,password).setVisible(true);
                }
            }catch(Exception ex){
                System.out.println(e);
            }

        }else if(e.getSource() == clearButton){
            nameTextField.setText(null);
            dateChooser.setDate(null);
            authorTextField.setText(null);
            dateChooser.setDate(null);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new Admin(username,password).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new BookRegistration("","");
    }
}
