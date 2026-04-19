package gui;

import model.User;
import service.AuthService;

import javax.swing.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login");
        setSize(300,200);
        setLayout(null);

        JTextField user = new JTextField();
        user.setBounds(50,30,200,25);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(50,70,200,25);

        JButton btn = new JButton("Login");
        btn.setBounds(100,110,100,30);

        add(user); add(pass); add(btn);

        AuthService auth = new AuthService();

        btn.addActionListener(e -> {
            User u = auth.login(user.getText(), new String(pass.getPassword()));
            if (u != null) {
                new Dashboard(u);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong login");
            }
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}
