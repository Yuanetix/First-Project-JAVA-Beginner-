import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class Choose {
	private JFrame frame;

	public static void main(String[] args) {
		new Choose();
	}

	public Choose() {
		frame = new JFrame("Choose Login Type");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(700, 600);
		frame.setLayout(new BorderLayout());
		frame.getContentPane().setBackground(Color.DARK_GRAY);
		frame.setLocationRelativeTo(null);

		JPanel signUpPanel = new JPanel();
		signUpPanel.setPreferredSize(new Dimension(300, 600));
		signUpPanel.setBackground(Color.WHITE);
		signUpPanel.setLayout(new BoxLayout(signUpPanel, BoxLayout.Y_AXIS));

		ImageIcon icon = new ImageIcon("C:/Users/Yuan/Downloads/SMS.png");
		Image img = icon.getImage().getScaledInstance(250, 200, Image.SCALE_SMOOTH);
		JLabel imageLabel = new JLabel(new ImageIcon(img));
		imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel text = new JLabel("Sign up Your Account", SwingConstants.CENTER);
		text.setFont(new Font("Lucida Sans", Font.BOLD, 16));
		text.setAlignmentX(Component.CENTER_ALIGNMENT);

		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.WHITE);

		JButton studentB = new JButton("Student");
		JButton teacherB = new JButton("Teacher");

		Font buttonFont = new Font("Lucida Sans", Font.BOLD, 14);
		Color buttonColor = Color.DARK_GRAY;
		Color textColor = Color.WHITE;
		Dimension buttonSize = new Dimension(200, 40);

		studentB.setForeground(textColor);
		studentB.setBackground(buttonColor);
		studentB.setFont(buttonFont);
		studentB.setFocusPainted(false);
		studentB.setPreferredSize(buttonSize);

		teacherB.setForeground(textColor);
		teacherB.setBackground(buttonColor);
		teacherB.setFont(buttonFont);
		teacherB.setFocusPainted(false);
		teacherB.setPreferredSize(buttonSize);

		buttonPanel.add(studentB);
		buttonPanel.add(teacherB);

		signUpPanel.add(Box.createVerticalStrut(30));
		signUpPanel.add(imageLabel);
		signUpPanel.add(Box.createVerticalStrut(10));
		signUpPanel.add(text);
		signUpPanel.add(Box.createVerticalStrut(20));
		signUpPanel.add(buttonPanel);

		JPanel infoPanel = new JPanel();
		infoPanel.setPreferredSize(new Dimension(380, 600));
		infoPanel.setBackground(Color.LIGHT_GRAY);
		infoPanel.setLayout(new BorderLayout());

		JTextArea infoText = new JTextArea("\nWelcome to YuanaLEARN\n\n\n\n" + "Please select your login type:\n\n"
				+ "- Students can view their grades.\n" + "- Teachers can manage student records.\n\n"
				+ "Click the appropriate button to proceed.");
		infoText.setFont(new Font("Lucida Sans", Font.PLAIN, 18));
		infoText.setLineWrap(true);
		infoText.setWrapStyleWord(true);
		infoText.setEditable(false);
		infoText.setBackground(Color.DARK_GRAY);
		infoText.setForeground(Color.WHITE);
		infoText.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		infoPanel.add(infoText, BorderLayout.CENTER);

		frame.add(signUpPanel, BorderLayout.WEST);
		frame.add(infoPanel, BorderLayout.CENTER);

		studentB.addActionListener(e -> {
			frame.setVisible(false);
			new LoginStudent();
		});

		teacherB.addActionListener(e -> {
			frame.setVisible(false);
			new loginTeacher();
		});

		frame.setVisible(true);
	}
}
