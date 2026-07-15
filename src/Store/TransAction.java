package Store;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.ResultSet;

public class TransAction extends JFrame implements ActionListener {

    JTextField searchField;
    JTable table;
    DefaultTableModel tableModel;

    JButton backButton,refreshButton,searchButton,printButton,exitButton;

    Conn conn;

    String username;
    String password;

    public TransAction(String username,String password){

        this.username = username;
        this.password = password;

        conn = new Conn();

        setTitle("Book Transaction");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800,500);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10,10));
        getContentPane().setBackground(Color.BLACK);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        topPanel.setBackground(Color.BLACK);
        add(topPanel,BorderLayout.NORTH);

        printButton = new JButton("PRINT");
        styleButton(printButton);
        printButton.addActionListener(this);
        topPanel.add(printButton);

        backButton = new JButton("BACK");
        styleButton(backButton);
        backButton.addActionListener(this);
        topPanel.add(backButton);

        exitButton = new JButton("EXIT");
        styleButton(exitButton);
        exitButton.addActionListener(this);
        topPanel.add(exitButton);

        table = new JTable();
        tableModel = new DefaultTableModel(
                new String[] {"Book ID","Title","Person Name","Date","Status"},0
        );
        table.setModel(tableModel);

        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setFont(new Font("Serif",Font.PLAIN,20));
        table.setRowHeight(30);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Serif",Font.BOLD,20));
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setBackground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(Color.BLACK);
        scrollPane.getViewport().setBackground(Color.BLACK);

        TitledBorder titledBorder = BorderFactory.createTitledBorder("Book Transaction History");
        titledBorder.setTitleFont(new Font("Times New Roman",Font.BOLD,20));
        titledBorder.setTitleColor(Color.WHITE);
        scrollPane.setBorder(titledBorder);
        add(scrollPane,BorderLayout.CENTER);

        loadTaleData();

        setVisible(true);
    }

    private void styleButton(JButton button){
        button.setPreferredSize(new Dimension(150,50));
        button.setBackground(Color.BLUE);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Serif",Font.BOLD,21));
    }

    private void loadTaleData(){
        tableModel.setRowCount(0);

        try{
            String query = "select * from issuereturn";
            ResultSet rs = conn.s.executeQuery(query);

            while(rs.next()){
                String BookID = rs.getString("bookID");
                String Title = rs.getString("title");
                String  PersonName = rs.getString("personName");
                String  Date = rs.getString("date");
                String  Status = rs.getString("status");

                tableModel.addRow(new Object[]{BookID,Title,PersonName,Date,Status});
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e){

        if(e.getSource() == backButton){
            setVisible(false);
            new Admin(username,password).setVisible(true);

        }else if(e.getSource() == refreshButton){
            loadTaleData();

        }else if(e.getSource() == printButton){

            try{
                boolean complete = table.print();
                if(complete){
                    JOptionPane.showMessageDialog(null,"Transaction Printed SuccessFully","Print",JOptionPane.INFORMATION_MESSAGE);
                }else{
                    JOptionPane.showMessageDialog(null,"Transaction Printed UnSuccessFully","Print",JOptionPane.ERROR_MESSAGE);
                }

            }catch(PrinterException ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,"Error","Print",JOptionPane.ERROR_MESSAGE);
            }

        }else if(e.getSource() == exitButton){
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new TransAction("","");
    }
}
