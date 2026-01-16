import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class studentView {
    private JFrame frame;

    public studentView() {
        frame = new JFrame("Student View");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 680);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Color.DARK_GRAY);
        sidebar.setPreferredSize(new Dimension(250, 680));

        Color buttonColor = new Color(50, 50, 50);
        Color textColor = Color.WHITE;
        Font buttonFont = new Font("Arial", Font.PLAIN, 20);

        JButton profile = new JButton("Profile");
        profile.setAlignmentX(Component.CENTER_ALIGNMENT);
        profile.setBackground(buttonColor);
        profile.setForeground(textColor);
        profile.setFont(buttonFont);
        profile.setFocusPainted(false);
        profile.setBorderPainted(false);
        profile.setMaximumSize(new Dimension(200, 50));

        JButton viewGrades = new JButton("View Grades");
        viewGrades.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewGrades.setBackground(buttonColor);
        viewGrades.setForeground(textColor);
        viewGrades.setFont(buttonFont);
        viewGrades.setFocusPainted(false);
        viewGrades.setBorderPainted(false);
        viewGrades.setMaximumSize(new Dimension(200, 50));

        JButton message = new JButton("Message");
        message.setAlignmentX(Component.CENTER_ALIGNMENT);
        message.setBackground(buttonColor);
        message.setForeground(textColor);
        message.setFont(buttonFont);
        message.setFocusPainted(false);
        message.setBorderPainted(false);
        message.setMaximumSize(new Dimension(200, 50));

        JButton logOut = new JButton("Log Out");
        logOut.setAlignmentX(Component.CENTER_ALIGNMENT);
        logOut.setBackground(buttonColor);
        logOut.setForeground(textColor);
        logOut.setFont(buttonFont);
        logOut.setFocusPainted(false);
        logOut.setBorderPainted(false);
        logOut.setMaximumSize(new Dimension(200, 50));

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(profile);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(viewGrades);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(message);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logOut);
        sidebar.add(Box.createVerticalStrut(20));

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(new JScrollPane(), BorderLayout.CENTER);
        frame.setVisible(true);
    }

  
}
