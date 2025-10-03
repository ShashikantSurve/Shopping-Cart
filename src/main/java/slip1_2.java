
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class slip1_2 extends JFrame implements ActionListener {

    public JTextField txtEno, txtName, txtDesignation, txtSalary;
    public JButton btnSave;

    public slip1_2() {
        setTitle("Employee Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Employee No:"));
        txtEno = new JTextField();
        add(txtEno);

        add(new JLabel("Employee Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Designation:"));
        txtDesignation = new JTextField();
        add(txtDesignation);

        add(new JLabel("Salary :"));
        txtSalary = new JTextField();
        add(txtSalary);

        btnSave = new JButton("Save");
        add(btnSave);

        btnSave.addActionListener(this);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        int eno = Integer.parseInt(txtEno.getText());
        String ename = txtName.getText();
        String designation = txtDesignation.getText();
        double salary = Double.parseDouble(txtSalary.getText());
        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "root");

            PreparedStatement pstmt = con.prepareStatement("insert into employee values(?,?,?,?)");

            if (ae.getSource() == btnSave) {
                pstmt.setInt(1, eno);
                pstmt.setString(2, ename);
                pstmt.setString(3, designation);
                pstmt.setDouble(4, salary);
                pstmt.executeUpdate();
            }

            System.out.println("Query Executed" );
            con.close();
        } catch (SQLException e) {
            System.out.println("Error while executing query " + e);
        } catch (ClassNotFoundException e) {
            System.out.println("Error while executing query " + e);
        }

    }

    public static void main(String[] args) {
        new slip1_2();
    }
}
