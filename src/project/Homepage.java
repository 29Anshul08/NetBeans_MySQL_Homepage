package project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Homepage extends JFrame {
    public Homepage(String username) {
        setTitle("Homepage");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titleLabel = new JLabel("Welcome to the Homepage", SwingConstants.CENTER);
        titleLabel.setBounds(50, 20, 300, 30);
        panel.add(titleLabel);

        JLabel greetingLabel = new JLabel("Hello, " + username + "!", SwingConstants.CENTER);
        greetingLabel.setBounds(50, 60, 300, 25);
        panel.add(greetingLabel);

        JButton viewProfileButton = new JButton("View Profile");
        viewProfileButton.setBounds(125, 100, 150, 25);
        panel.add(viewProfileButton);

        JButton settingsButton = new JButton("Settings");
        settingsButton.setBounds(125, 140, 150, 25);
        panel.add(settingsButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(125, 180, 150, 25);
        panel.add(logoutButton);

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });

        add(panel);
    }
}
