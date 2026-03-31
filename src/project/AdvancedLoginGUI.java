package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class AdvancedLoginGUI extends JFrame {
    JLabel title, userLabel, passLabel, msg;
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, registerBtn;
    JCheckBox showPassword;

    HashMap<String, String> users = new HashMap<>();

    public AdvancedLoginGUI() {
        users.put("coding", "seekho");
        users.put("rakesh", "1234");

        setTitle("Java Swing Login System");
        setSize(500, 500);
        setLayout(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        title = new JLabel("Welcome to Coding Seekho");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBounds(100, 40, 300, 30);

        userLabel = new JLabel("Username");
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(80, 120, 100, 30);

        usernameField = new JTextField();
        usernameField.setBounds(200, 120, 180, 30);

        passLabel = new JLabel("Password");
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(80, 180, 100, 30);

        passwordField = new JPasswordField();
        passwordField.setBounds(200, 180, 180, 30);

        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(200, 220, 150, 30);
        showPassword.setBackground(new Color(30, 30, 30));
        showPassword.setForeground(Color.WHITE);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 300, 100, 35);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(260, 300, 100, 35);

        msg = new JLabel();
        msg.setForeground(Color.YELLOW);
        msg.setBounds(120, 360, 300, 30);

        add(title);
        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(showPassword);
        add(loginBtn);
        add(registerBtn);
        add(msg);

        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        });

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> registerUser());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            msg.setText("Please fill all fields");
            return;
        }

        if (users.containsKey(username) && users.get(username).equals(password)) {
            msg.setText("Login Successful ✅");
        } else {
            msg.setText("Invalid Username or Password ❌");
        }
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            msg.setText("Enter username and password first");
            return;
        }

        users.put(username, password);
        msg.setText("User Registered Successfully 🎉");
    }

    public static void main(String[] args) {
        new AdvancedLoginGUI();
    }
}

