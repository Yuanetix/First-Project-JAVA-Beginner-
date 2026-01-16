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

public class teacherView {
    private JFrame frame;

    public teacherView() {
        frame = new JFrame("Teacher View");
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

        JButton studentList = new JButton("Student List");
        studentList.setAlignmentX(Component.CENTER_ALIGNMENT);
        studentList.setBackground(buttonColor);
        studentList.setForeground(textColor);
        studentList.setFont(buttonFont);
        studentList.setFocusPainted(false);
        studentList.setBorderPainted(false);
        studentList.setMaximumSize(new Dimension(200, 50));

        JButton addGrades = new JButton("Add Grades");
        addGrades.setAlignmentX(Component.CENTER_ALIGNMENT);
        addGrades.setBackground(buttonColor);
        addGrades.setForeground(textColor);
        addGrades.setFont(buttonFont);
        addGrades.setFocusPainted(false);
        addGrades.setBorderPainted(false);
        addGrades.setMaximumSize(new Dimension(200, 50));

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
        sidebar.add(studentList);
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(addGrades);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logOut);
        sidebar.add(Box.createVerticalStrut(20));

        frame.add(sidebar, BorderLayout.WEST);
        frame.add(new JScrollPane(), BorderLayout.CENTER);
        frame.setVisible(true);
    }

  
}
