package Store;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class CardApprove extends JFrame implements ActionListener {

    JTextField formNoTextField;
    JButton approveButton,backButton;

    CardApprove(){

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

        JLabel cardApproveLabel= new JLabel("Please Enter Your Form Number");
        cardApproveLabel.setBounds(250,170,450,40);
        cardApproveLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        cardApproveLabel.setForeground(Color.YELLOW);
        lg_image.add(cardApproveLabel);

        formNoTextField = new JTextField();
        formNoTextField.setBounds(350,260,250,40);
        formNoTextField.setFont(new Font("Times New Roman",Font.BOLD,30));
        formNoTextField.setForeground(Color.BLACK);
        formNoTextField.setBackground(Color.GRAY);
        lg_image.add(formNoTextField);

        approveButton = new JButton("Approve The Card");
        approveButton.setBounds(70,400,250,50);
        approveButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        approveButton.setForeground(Color.WHITE);
        approveButton.setBackground(Color.RED);
        approveButton.addActionListener(this);
        lg_image.add(approveButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,400,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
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

        String formNo = formNoTextField.getText();

        Random rand = new Random();
        String username = "" + Math.abs(rand.nextInt()) % 900000000L + 1000000L;
        String password = "" + Math.abs(rand.nextInt()) % 9000L + 1000L;

        if(e.getSource() == approveButton){

            try{
                if(formNoTextField.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter Your Form No");
                }else{
                    Conn conn = new Conn();
                    String query = "insert into personcarddetails (formNo,username,password) values("
                            + "'" + formNo + "',"
                            + "'" + username + "',"
                            + "'" + password + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Your Card Approved \n Your username is " + username + " \n password is " + password);
                    formNoTextField.setText(null);
                    new login().setVisible(true);
                }
            }catch(Exception ex){
                System.out.println(e);
            }
        }else if(e.getSource() == backButton){
            setVisible(false);
            new login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new CardApprove();
    }
}
