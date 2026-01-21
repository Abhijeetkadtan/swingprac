import javax.swing.*;
import java.awt.*;

public class DashBoardFrame extends JFrame {

    public DashBoardFrame(String username) {
        setTitle("Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center
        initUI(username);
        setVisible(true);
    }

    private void initUI(String username) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);

    welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(welcomeLabel);
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            dispose(); //close dashboard
            new LoginFrame();

        });
        panel.add(welcomeLabel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.SOUTH);
        add(panel);

}}
