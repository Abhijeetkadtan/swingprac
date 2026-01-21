import javax.swing.*;
import java.awt.*;

public class HelloSwing {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Hello Swing");

//        frame.setSize(400, 200);
//        frame.setLocation(100, 100);
        frame.setBounds(100, 100, 400, 400);

//        frame.setLayout(new GridLayout(3,2 ,10,10));
//        frame.setLayout(null);
        frame.setLayout(new GridLayout(3,2,1,1));

        JLabel username= new JLabel("Username :");
        username.setBounds(100, 100, 100, 30);
        frame.add(username);

        JTextField textField = new JTextField();
        textField.setBounds(200, 100, 100, 30);
        frame.add(textField);


        JLabel password= new JLabel("Password :");
        password.setBounds(100, 150, 100, 30);
        frame.add(password);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(200, 150, 100, 30);
//        passwordField.setEchoChar('*');
        frame.add(passwordField);
        frame.add(new JLabel("")); // empty cell
        JButton button= new JButton("Login");
        button.setBounds(150, 200, 100, 30);
        frame.add(button);
        button.addActionListener(e -> {
            String usernameVar=textField.getText();
            String passwordVar=new String( passwordField.getPassword());
            if(usernameVar.equals("admin") && passwordVar.equals("1234")){
            JOptionPane.showMessageDialog(frame, "Login Successful!");
            }else{
            JOptionPane.showMessageDialog(frame, "Invalid Credentials");
            }
                });
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }

}
