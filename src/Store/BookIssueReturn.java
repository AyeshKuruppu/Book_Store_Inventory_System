package Store;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookIssueReturn extends JFrame implements ActionListener {

    JTextField IDTextField,titleTextField,pNameTextField;
    JButton IssueReturn,clearButton,exitButton,previousButton;
    JDateChooser dateChooser;
    JRadioButton issueRadioButton,returnRadioButton;

    String username;
    String password;

    BookIssueReturn(String username,String password){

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

        JLabel title1 = new JLabel("Page 1 : Book ISSUE / RETURN");
        title1.setBounds(30,80,550,40);
        title1.setFont(new Font("Times New Roman",Font.BOLD,30));
        title1.setForeground(Color.CYAN);
        lg_image.add(title1);

        JLabel id= new JLabel("Book ID");
        id.setBounds(120,140,450,40);
        id.setFont(new Font("Times New Roman",Font.BOLD,25));
        id.setForeground(Color.YELLOW);
        lg_image.add(id);

        IDTextField = new JTextField();
        IDTextField.setBounds(300,140,500,40);
        IDTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        IDTextField.setForeground(Color.BLACK);
        IDTextField.setBackground(Color.GRAY);
        lg_image.add(IDTextField);

        JLabel Title = new JLabel("Title");
        Title.setBounds(120,200,450,40);
        Title.setFont(new Font("Times New Roman",Font.BOLD,25));
        Title.setForeground(Color.YELLOW);
        lg_image.add(Title);

        titleTextField = new JTextField();
        titleTextField.setBounds(300,200,500,40);
        titleTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        titleTextField.setForeground(Color.BLACK);
        titleTextField.setBackground(Color.GRAY);
        lg_image.add(titleTextField);

        JLabel PName = new JLabel("Person Name");
        PName.setBounds(120,260,450,40);
        PName.setFont(new Font("Times New Roman",Font.BOLD,25));
        PName.setForeground(Color.YELLOW);
        lg_image.add(PName);

        pNameTextField = new JTextField();
        pNameTextField.setBounds(300,260,500,40);
        pNameTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        pNameTextField.setForeground(Color.BLACK);
        pNameTextField.setBackground(Color.GRAY);
        lg_image.add(pNameTextField);

        JLabel date = new JLabel(" Date");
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

        JLabel gender = new JLabel("Status");
        gender.setBounds(120,380,450,40);
        gender.setFont(new Font("Times New Roman",Font.BOLD,25));
        gender.setForeground(Color.yellow);
        lg_image.add(gender);

        issueRadioButton = new JRadioButton("Issue");
        issueRadioButton.setBounds(300,380,150,40);
        issueRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        issueRadioButton.setForeground(Color.BLACK);
        issueRadioButton.setBackground(Color.GRAY);
        //maleRadioButton.setOpaque(false);
        lg_image.add(issueRadioButton);

        returnRadioButton = new JRadioButton("Return");
        returnRadioButton.setBounds(650,380,150,40);
        returnRadioButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        returnRadioButton.setForeground(Color.BLACK);
        returnRadioButton.setBackground(Color.GRAY);
        //femaleRadioButton.setOpaque(false);
        lg_image.add(returnRadioButton);

        ButtonGroup buttongroup = new ButtonGroup();
        buttongroup.add(issueRadioButton);
        buttongroup.add(returnRadioButton);

        IssueReturn= new JButton("Issue/Return");
        IssueReturn.setBounds(50,450,160,50);
        IssueReturn.setFont(new Font("Times New Roman",Font.BOLD,20));
        IssueReturn.setForeground(Color.WHITE);
        IssueReturn.setBackground(Color.RED);
        IssueReturn.addActionListener(this);
        lg_image.add(IssueReturn);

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

        String bookID = IDTextField.getText();
        String title = titleTextField.getText();
        String personName = pNameTextField.getText();
        String date = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();

        String status = null;

        if(issueRadioButton.isSelected()){
            status = "Issued";
        }else if(returnRadioButton.isSelected()){
            status = "Returned";
        }

        if(e.getSource() == IssueReturn){
            try{
                if(bookID.equals("") || title.equals("") || personName.equals("") || date.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter All Fields");
                }else{
                    Conn conn = new Conn();
                    String query = "insert into issuereturn (bookID,title,personName,date,status) values("
                            + "'" + bookID + "',"
                            + "'" + title + "',"
                            + "'" + personName + "',"
                            + "'" + date + "',"
                            + "'" + status + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Successful");

                    setVisible(false);
                    new Admin(username,password).setVisible(true);
                }
            }catch(Exception ex){
                System.out.println(e);
            }

        }else if(e.getSource() == clearButton){
            IDTextField.setText(null);
            titleTextField.setText(null);
            pNameTextField.setText(null);
            dateChooser.setDate(null);
            issueRadioButton.setSelected(false);
            returnRadioButton.setSelected(false);

        }else if(e.getSource() == exitButton){
            System.exit(0);

        }else if(e.getSource() == previousButton){
            setVisible(false);
            new Admin(username,password).setVisible(true);
        }
    }

    public static void main(String[] args) {
       new  BookIssueReturn("","");
    }
}
