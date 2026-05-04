 package Frontend;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import javax.swing.ImageIcon;

import com.mysql.cj.xdevapi.Statement;
import com.toedter.calendar.JDateChooser;

import BusinessLayer.BLUser;
import Helper.InputException;
import Model.User;

public class RegistrationForm extends JInternalFrame {
	private JTextField name;
	private JTextField address;
	private JTextField email;
	private JTextField txtPassword;
	private JTextField username;
	private JTextField mobile;
	private JTextField Creditcard;
	private JTextField textCompanyName;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegistrationForm frame = new RegistrationForm();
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
	public RegistrationForm() {
		setTitle("Luton Hotel");
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 845, 421);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		JLabel lblNewLabel = new JLabel("For Only Corporate Customer");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setBounds(470, 224, 186, 14);
		desktopPane.add(lblNewLabel);
		
		
		JLabel lblNewLabel_5 = new JLabel("Regestration Form");
		lblNewLabel_5.setFont(new Font("Times New Roman", Font.BOLD, 16));
		lblNewLabel_5.setForeground(Color.WHITE);
		lblNewLabel_5.setBounds(343, 11, 146, 14);
		desktopPane.add(lblNewLabel_5);
		
		
		JLabel lblName = new JLabel("Name:");
		lblName.setForeground(Color.WHITE);
		lblName.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblName.setBounds(49, 35, 46, 14);
		desktopPane.add(lblName);
		
		name = new JTextField();
		name.setBounds(148, 32, 260, 20);
		desktopPane.add(name);
		name.setColumns(10);
		
		JLabel lblAddress = new JLabel("Address:");
		lblAddress.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblAddress.setForeground(Color.WHITE);
		lblAddress.setBounds(49, 66, 58, 14);
		desktopPane.add(lblAddress);
		
		address = new JTextField();
		address.setBounds(148, 63, 260, 20);
		desktopPane.add(address);
		address.setColumns(10);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblEmail.setForeground(Color.WHITE);
		lblEmail.setBounds(49, 97, 46, 14);
		desktopPane.add(lblEmail);
		
		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblPassword.setForeground(Color.WHITE);
		lblPassword.setBounds(49, 131, 71, 14);
		desktopPane.add(lblPassword);
		
		JLabel lblUsername = new JLabel("Username:");
		lblUsername.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblUsername.setForeground(Color.WHITE);
		lblUsername.setBounds(49, 156, 71, 14);
		desktopPane.add(lblUsername);
		
		JLabel lblNewLabel_1 = new JLabel("Mobile:");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setBounds(49, 192, 46, 14);
		desktopPane.add(lblNewLabel_1);
		
		
		email = new JTextField();
		email.setBounds(148, 94, 260, 20);
		desktopPane.add(email);
		email.setColumns(10);
		
		txtPassword = new JTextField();
		txtPassword.setBounds(148, 128, 260, 20);
		desktopPane.add(txtPassword);
		txtPassword.setColumns(10);
		
		username = new JTextField();
		username.setBounds(148, 158, 260, 20);
		desktopPane.add(username);
		username.setColumns(10);
		
		mobile = new JTextField();
		mobile.setBounds(148, 189, 260, 20);
		desktopPane.add(mobile);
		mobile.setColumns(10);
		
		JLabel CustomerType = new JLabel("Customer Type:");
		CustomerType.setFont(new Font("Times New Roman", Font.BOLD, 14));
		CustomerType.setForeground(Color.WHITE);
		CustomerType.setBounds(44, 224, 106, 14);
		desktopPane.add(CustomerType);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"customer", "Corporate"}));
		comboBox.setFont(new Font("Times New Roman", Font.PLAIN, 12));
//		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Individual Customer", "Corporate Customer", " "}));
		comboBox.addItem("Individual");
		comboBox.addItem("Corporate");
		comboBox.setBounds(148, 221, 260, 22);
		desktopPane.add(comboBox);
		
		Creditcard = new JTextField();
		Creditcard.setBounds(148, 254, 260, 20);
		desktopPane.add(Creditcard);
		Creditcard.setColumns(10);
		
		JLabel CreditCard = new JLabel("Credit Card:");
		CreditCard.setFont(new Font("Times New Roman", Font.BOLD, 14));
		CreditCard.setForeground(Color.WHITE);
		CreditCard.setBounds(49, 256, 89, 14);
		desktopPane.add(CreditCard);
		
		JButton btnRegister = new JButton("Register");
		btnRegister.setForeground(Color.BLUE);
		btnRegister.setBackground(Color.WHITE);
		btnRegister.setFont(new Font("Times New Roman", Font.BOLD, 14));
	    btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			
				
				 
	                try {
	                	User ut= new User();
	                	ut.setName(name.getText());
	                	ut.setAddress(address.getText());
	                	ut.setEmail(email.getText());
	                	ut.setPassword(txtPassword.getText());
	                	ut.setCustomerType(comboBox.getSelectedItem().toString());
	                	ut.setMobile(mobile.getText());
	                	ut.setCreditcard(Creditcard.getText());
	                	ut.setCompanyName(textCompanyName.getText());
	                	
//	                dateChooser.getText();
	                	ut.setUsername(username.getText());
	                	 
	                	BLUser st= new BLUser();
						st.setUser(ut);
						ut=st.save();
						JOptionPane.showMessageDialog(null,"success");
	                }catch (InputException e1) {
						JOptionPane.showMessageDialog(null,e1.getMessage());
			
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
//					e1.printStackTrace();
				}
					/*} catch (InputException e1) {
						
						 
						e1.printStackTrace();
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}*/
	                
	                
	                 

//	                String msg = "" + Name;
//	                msg += " \n";
//	                if (len != 10) {
//	                    JOptionPane.showMessageDialog(btnRegister, "Enter a valid mobile number");
//	                }
//
//	                try {
//	                    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
//
//	                    String query = "INSERT INTO customer values('" + Name + "','" + Address + "','" + Email + "','" +
//	                        Password + "','" + Email + "','" + mobile + "','"+CreditCard+"')";
//
//	                    java.sql.Statement sta = connection.createStatement();
//	                    int x = sta.executeUpdate(query);
//	                    if (x == 0) {
//	                        JOptionPane.showMessageDialog(btnRegister, "This is alredy exist");
//	                    } else {
//	                        JOptionPane.showMessageDialog(btnRegister,
//	                            "Welcome, " + msg + "Your account is sucessfully created");
//	                    }
//	                    connection.close();
//	                } catch (Exception exception) {
//	                    exception.printStackTrace();
//	                }
				
			//	Login lg = new Login ();
				//desktopPane.add(lg);
				//lg.setVisible(true);
			}
		});
		btnRegister.setBounds(117, 318, 89, 23);
		desktopPane.add(btnRegister);
		
		JButton btnCancelRegister = new JButton("Cancel Register");
		btnCancelRegister.setForeground(Color.BLUE);
		btnCancelRegister.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnCancelRegister.setBackground(Color.WHITE);
		btnCancelRegister.setBounds(246, 318, 146, 23);
		desktopPane.add(btnCancelRegister);
		
		JLabel CompanyName = new JLabel("Company Name:");
		CompanyName.setFont(new Font("Times New Roman", Font.BOLD, 14));
		CompanyName.setForeground(Color.WHITE);
		CompanyName.setBounds(470, 256, 115, 14);
		desktopPane.add(CompanyName);
		
		textCompanyName = new JTextField();
		textCompanyName.setBounds(595, 253, 224, 20);
		desktopPane.add(textCompanyName);
		textCompanyName.setColumns(10);
		
		
		
		JLabel image = new JLabel("New label");
		image.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\ASSi.jpg"));
		image.setBounds(0, 0, 829, 391);
		desktopPane.add(image);

	}
}
