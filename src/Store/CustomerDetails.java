package Store;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Vector;

public class CustomerDetails extends JFrame implements ActionListener {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;
    JComboBox searchColumBox;
    JButton searchButton,refreshButton,printButton,backButton,exitButton;

    String username;
    String password;

    Connection conn;

    public CustomerDetails(String username,String password){
        this.username = username;
        this.password = password;

        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30,30,30));

        model = new DefaultTableModel();
        table = new JTable(model);
        table.setBackground(new Color(30,30,30));
        table.setForeground(new Color(250,250,250));
        table.setFont(new Font("Serif",Font.PLAIN,18));
        table.setRowHeight(30);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Serif",Font.BOLD,18));
        tableHeader.setBackground(new Color(30,30,30));
        tableHeader.setForeground(new Color(250,250,250));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane,BorderLayout.CENTER);

        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(new Color(30,30,30));

        JLabel searchLabel = new JLabel("SEARCH BY");
        searchLabel.setForeground(new Color(250,250,250));
        searchLabel.setFont(new Font("Times New Roman",Font.BOLD,18));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Serif",Font.BOLD,18));

        String [] searchColum = {
                "Form No",
                "Person Name",
                "Address",
                "DOB",
                "Gender",
                "Phone No",
                "Near City",
                "Register Date",
                "Email"
        };

        searchColumBox = new JComboBox<>(searchColum);
        searchColumBox.setFont(new Font("Serif",Font.BOLD,18));
        searchColumBox.setBackground(new Color(30,30,30));
        searchColumBox.setForeground(new Color(250,250,250));

        searchButton = new JButton("SEARCH");
        styleButtons(searchButton,new Color(0,123,255));

        refreshButton = new JButton("REFRESH");
        styleButtons(refreshButton,new Color(40,167,69));

        printButton = new JButton("PRINT");
        styleButtons(printButton,new Color(220,53,69));

        backButton = new JButton("BACK");
        styleButtons(backButton,new Color(255,193,7));

        exitButton = new JButton("EXIT");
        styleButtons(exitButton,new Color(40,170,80));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchColumBox);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        searchPanel.add(printButton);
        searchPanel.add(backButton);
        searchPanel.add(exitButton);

        add(searchPanel,BorderLayout.NORTH);

        conn = new Conn().c;

        loadTableData(null,null);

        searchButton.addActionListener(e-> searchAction());
        refreshButton.addActionListener(e->loadTableData(null,null));
        printButton.addActionListener(e->{
            try{
                table.print();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        });

        backButton.addActionListener(e->{
            setVisible(false);
            new Admin(username,password).setVisible(true);
        });

        exitButton.addActionListener(e-> System.exit(0));

        setTitle("Customer Details");
        setSize(1200,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    public void styleButtons(JButton button,Color color){
        button.setPreferredSize(new Dimension(150,50));
        button.setBackground(color);
        button.setForeground(new Color(250,250,250));
        button.setFont(new Font("Serif",Font.BOLD,18));
    }

    private void loadTableData(String colum,String value){
        try{
            String query  = "SELECT p1.formNo, " +
                    "p1.personName AS `Person Name`, " +
                    "p1.address AS `Address`, " +
                    "p1.dob AS `DOB`, " +
                    "p1.gender AS `Gender`, " +
                    "p2.phoneNo AS `Phone No`, " +
                    "p2.nearCity AS `Near City`, " +
                    "p2.email AS `Email` " +
                    "FROM personaldetails1 p1 " +
                    "JOIN personaldetails2 p2 ON p1.formNo = p2.formNo";



            if(colum != null && value != null && !value.isEmpty()){
                String actualColumn = switch (colum) {
                    case "Form No" -> "p1.formNo";
                    case "Person Name" -> "p1.personName";
                    case "Address" -> "p1.address";
                    case "DOB" -> "p1.dob";
                    case "Gender" -> "p1.gender";
                    case "Phone No" -> "p2.phoneNo";
                    case "Near City" -> "p2.nearCity";
                    case "Register Date" -> "p2.regDate";
                    case "Email" -> "p2.email";
                    default -> colum;
                };

                query += "  where " + actualColumn + " Like?";
            }

            PreparedStatement ptstmt = conn.prepareStatement(query);
            if(colum != null && value != null && !value.isEmpty()){
                ptstmt.setString(1,"%"+value+"%");
            }
            ResultSet rs = ptstmt.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();

            model.setRowCount(0);
            model.setColumnCount(0);

            int cols = rsmd.getColumnCount();
            Vector<String> colmNames = new Vector<>();
            for(int i=1; i<cols; i++){
                colmNames.add(rsmd.getColumnName(i));
            }
            model.setColumnIdentifiers(colmNames);
            while(rs.next()){
                Vector <String> row = new Vector<>();
                for(int i=0; i<cols; i++){
                    row.add(rs.getString(i+1));
                }
                model.addRow(row);
            }

        }catch(SQLException ex){
            ex.printStackTrace();
        }
    }

    private void searchAction(){
        String searchValue = searchField.getText();
        String searchColum = searchColumBox.getSelectedItem().toString();
        loadTableData(searchColum,searchValue);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == exitButton){
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new CustomerDetails("","");
    }
}
