import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {
    JTextField nameField, emailField;
    JButton submit;
    Connection con;

    StudentRegistrationForm() {
        setTitle("Student Registration Form");
        setSize(400, 300);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        submit = new JButton("Submit");
        add(submit);
        submit.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", "root");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error");
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            String name = nameField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, email) VALUES(?, ?)");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student registered successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentRegistrationForm();
    }
}
