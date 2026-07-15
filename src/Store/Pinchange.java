package Store;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pinchange extends JFrame implements ActionListener {

    JTextField newPinTextField,reEnterNewPinTextField;
    JButton updatePasswordButton,backButton;

    String username;
    String password;

    Pinchange(String username,String password){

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

        JLabel newPin= new JLabel("Enter Your New Pin Number");
        newPin.setBounds(70,170,450,40);
        newPin.setFont(new Font("Times New Roman",Font.BOLD,30));
        newPin.setForeground(Color.YELLOW);
        lg_image.add(newPin);

        newPinTextField = new JTextField();
        newPinTextField.setBounds(510,170,250,40);
        newPinTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        newPinTextField.setForeground(Color.BLACK);
        newPinTextField.setBackground(Color.GRAY);
        lg_image.add(newPinTextField);

        JLabel reEnterPin = new JLabel("Re-Enter Your New Pin Number");
        reEnterPin.setBounds(70,270,450,40);
        reEnterPin.setFont(new Font("Times New Roman",Font.BOLD,30));
        reEnterPin.setForeground(Color.YELLOW);
        lg_image.add(reEnterPin);

        reEnterNewPinTextField = new JPasswordField();
        reEnterNewPinTextField.setBounds(510,270,250,40);
        reEnterNewPinTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
        reEnterNewPinTextField.setForeground(Color.BLACK);
        reEnterNewPinTextField.setBackground(Color.GRAY);
        lg_image.add(reEnterNewPinTextField);

        updatePasswordButton = new JButton("Update PIN");
        updatePasswordButton.setBounds(70,400,250,50);
        updatePasswordButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        updatePasswordButton.setForeground(Color.WHITE);
        updatePasswordButton.setBackground(new Color(56,123,21));
        updatePasswordButton.addActionListener(this);
        lg_image.add(updatePasswordButton);

        backButton = new JButton("BACK");
        backButton.setBounds(550,400,100,50);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.black);
        backButton.addActionListener(this);
        lg_image.add(backButton);

        setTitle("PIN Change ");
        setLayout(null);
        setSize(900,600);
        setLocation(300,70);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == updatePasswordButton){

            try{
                String newPin = newPinTextField.getText();
                String rePin = reEnterNewPinTextField.getText();

                if(!newPin.equals(rePin)){
                    JOptionPane.showMessageDialog(null,"PIN Number Doesn't Match");
                    return;
                }

                if(newPin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Enter New PIN");
                    return;
                }

                if(rePin.equals("")){
                    JOptionPane.showMessageDialog(null,"Please Re - Enter PIN");
                    return;
                }

                Conn conn = new Conn();
                String query = "update personcarddetails set password = '"+rePin+"' where username = '"+username+"'";
                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"PIN NUmber Updated Successfully");
                setVisible(false);
                new CustomerAdmin(username,password).setVisible(true);

            }catch(Exception ex){
                System.out.println(e);
            }

        }else if(e.getSource() == backButton){
            setVisible(false);
            new CustomerAdmin(username,password).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Pinchange("","");
    }


}
