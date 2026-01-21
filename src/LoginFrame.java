//import javax.swing.*;
//import java.awt.*;
//
//public class LoginFormUI {
//
//    public static void main(String[] args) {
//
//        SwingUtilities.invokeLater(() -> {
//
//            JFrame frame = new JFrame("Login Form");
//            frame.setSize(350, 200);
//            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//            JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
//
//            JLabel userLabel = new JLabel("Username:");
//            JTextField userField = new JTextField();
//
//            JLabel passLabel = new JLabel("Password:");
//            JPasswordField passField = new JPasswordField();
//
//            JButton loginBtn = new JButton("Login");
//
//            panel.add(userLabel);
//            panel.add(userField);
//            panel.add(passLabel);
//            panel.add(passField);
//            panel.add(new JLabel()); // empty cell
//            panel.add(loginBtn);
//
//            frame.add(panel);
//            frame.setVisible(true);
//            loginBtn.addActionListener(e -> {
//
//                String username = userField.getText();
//                String password = new String(passField.getPassword());
//
//                if (username.equals("admin") && password.equals("1234")) {
//                    JOptionPane.showMessageDialog(frame, "Login Successful!");
//                } else {
//                    JOptionPane.showMessageDialog(frame, "Invalid Credentials");
//                }
//            });
//
//        });
//    }
//}

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame{
    private  JTextField usernameField;
    private  JPasswordField passwordField;

    public LoginFrame(){
        setTitle("Login");
        setSize(350,200);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);//center
        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel());
        panel.add(loginButton);
       
        loginButton.addActionListener(e -> handleLogin());
        add(panel);


    }

    private void handleLogin() {
        String user = usernameField.getText();
        String pass = new String(passwordField.getPassword());

        if(user.equals("admin") && pass.equals("1234")){
        dispose();
        new DashBoardFrame(user);

        }else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials", "Error", JOptionPane.ERROR_MESSAGE);
        }
}}
