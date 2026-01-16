import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class loginTeacher {
    private JFrame frame;

    public loginTeacher() {
        frame = new JFrame("Teacher Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.DARK_GRAY);

        JPanel loginS = new JPanel();
        loginS.setBounds(100, 100, 480, 400);
        loginS.setBackground(Color.WHITE);
        loginS.setLayout(null);
        frame.add(loginS);

        Font lucidaFont = new Font("Lucida Sans", Font.BOLD, 13);

        JLabel titleLabel = new JLabel("Teacher Login");
        titleLabel.setBounds(190, 20, 200, 30);
        titleLabel.setFont(lucidaFont);
        loginS.add(titleLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 100, 100, 30);
        userLabel.setFont(lucidaFont);
        loginS.add(userLabel); 

        JTextField userField = new JTextField();
        userField.setBounds(160, 100, 250, 30);
        userField.setFont(new Font("Lucida Sans", Font.PLAIN, 13));
        loginS.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 100, 30);
        passLabel.setFont(lucidaFont);
        loginS.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(160, 160, 250, 30);
        loginS.add(passField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(60, 270, 150, 30);
        loginButton.setBackground(Color.DARK_GRAY);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(lucidaFont);
        loginS.add(loginButton);

        JButton backButton = new JButton("Back");
        backButton.setBounds(260, 270, 150, 30);
        backButton.setBackground(Color.LIGHT_GRAY);
        backButton.setForeground(Color.BLACK);
        backButton.setFont(lucidaFont);
        loginS.add(backButton);

        backButton.addActionListener(e -> {
            frame.setVisible(false);
            new Choose();
        });

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            if (username.equals("") && password.equals("")) {
                frame.setVisible(false);
                new teacherView();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid");
            }
        });

        frame.setVisible(true);
        frame.setLocationRelativeTo(null); 

    }
}