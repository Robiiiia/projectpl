package gui;

import model.Employee;
import service.EmployeeService;
import util.Validator;

import javax.swing.*;
import java.awt.*;

public class AddEmployeeDialog extends JDialog {

    public AddEmployeeDialog(JFrame parent, EmployeeService service) {
        super(parent, "Add Employee", true);

        setLayout(new GridLayout(6,2));

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField pos = new JTextField();
        JTextField sal = new JTextField();
        JTextField score = new JTextField();

        add(new JLabel("Name")); add(name);
        add(new JLabel("Email")); add(email);
        add(new JLabel("Position")); add(pos);
        add(new JLabel("Salary")); add(sal);
        add(new JLabel("Score")); add(score);

        JButton save = new JButton("Save");
        add(save);

        save.addActionListener(e -> {
            try {
                if (!Validator.isValidEmail(email.getText())) {
                    JOptionPane.showMessageDialog(this,"Invalid email");
                    return;
                }
                service.addEmployee(new Employee(
                        0,
                        name.getText(),
                        email.getText(),
                        pos.getText(),
                        Double.parseDouble(sal.getText()),
                        Integer.parseInt(score.getText())
                ));
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error input");
            }
        });
        setSize(300,300);
        setVisible(true);
    }
}

