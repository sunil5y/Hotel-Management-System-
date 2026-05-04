 package Frontend;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JDesktopPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;

public class Homepages extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Homepages frame = new Homepages();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Homepages() {
		setTitle("Luton Hotel");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1307, 732);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		JDesktopPane desktopPane = new JDesktopPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);
		
		JButton btnLog = new JButton("Login");
		btnLog.setForeground(Color.BLUE);
		btnLog.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnLog.setBackground(Color.WHITE);
		btnLog.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {			
			 Login lg = new Login ();
			desktopPane.add(lg);
			lg.setVisible(true);
			}
		});
		btnLog.setBounds(504, 30, 120, 23);
		desktopPane.add(btnLog);
		
		JButton btnRegister = new JButton("Register");
		btnRegister.setForeground(Color.BLUE);
		btnRegister.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnRegister.setBackground(Color.WHITE);
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 RegistrationForm rf = new RegistrationForm ();
					desktopPane.add(rf);
					rf.setVisible(true);
			}
		});
		btnRegister.setBounds(664, 30, 111, 23);
		desktopPane.add(btnRegister);
		
		JLabel lblWelcome = new JLabel("Wel Come To Luton Hotel");
		lblWelcome.setForeground(Color.BLUE);
		lblWelcome.setFont(new Font("Times New Roman", Font.BOLD, 70));
		lblWelcome.setBounds(234, 143, 963, 81);
		desktopPane.add(lblWelcome);
		
		JLabel lblImage = new JLabel("");
		lblImage.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\log.jpg"));
		lblImage.setBounds(0, 0, 1389, 743);
		desktopPane.add(lblImage);
	}
}
