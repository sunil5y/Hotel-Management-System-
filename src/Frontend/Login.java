 package Frontend;

import java.sql.*;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import javax.swing.JTextPane;
import javax.swing.plaf.DesktopPaneUI;

import BusinessLayer.BLAdmin;
import BusinessLayer.BLUser;
import DatabaseLayer.DLUser;

//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Connection;
import javax.swing.JOptionPane;
//import java.sql.DriverManager;
import Helper.InputException;
import Model.Admin;
import Model.Global;
import Model.JDBCLogin;
import Model.LoginLibs;
import Model.User;

import javax.swing.JPasswordField;

public class Login extends JInternalFrame {
	private JTextField username;
	private JPasswordField password;
	 JDesktopPane desktopPane = getDesktopPane();
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/*public void ustomer()
	{
	String Username=username.getText();
    String Password=password.getText();

            try                                                             // SQL Connection
            {
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
        Statement st=con.createStatement();
        String sql="select Username,Password from customer";
        ResultSet rs=st.executeQuery(sql);
        while(rs.next())

        {
           if (rs.getString(1).equals(Username) && rs.getString(2).equals(Password))
           {
                           JOptionPane.showMessageDialog(this, "login successful");
                           BookingForm book=new  BookingForm(); 
                            
                           book.setVisible(true);
                           //dispose();
           }
           else
           {
                          JOptionPane.showMessageDialog(this, "Invalid username or Password");               //// shows error
           }
        }
            }
            catch(Exception e)
            {
                            JOptionPane.showMessageDialog(this, e.getMessage());
          }
       

    }*/
	/**
	 * Create the frame.
	 */
	public Login() {
		setTitle("Luton Hotel");
		 
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 1178, 624);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		JButton btnHome = new JButton("Home");
		btnHome.setForeground(Color.BLUE);
		btnHome.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Homepages home = new Homepages();
		        home.setVisible(true);
		        desktopPane.add(home);
			}
		});
		btnHome.setFont(new Font("Times New Roman", Font.BOLD, 16));
		btnHome.setBounds(10, 0, 138, 23);
		desktopPane.add(btnHome);
		
		JLabel lbllogin = new JLabel("Login");
		lbllogin.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lbllogin.setBounds(613, 55, 46, 14);
		desktopPane.add(lbllogin);
		
		password = new JPasswordField();
		password.setBounds(556, 173, 237, 20);
		desktopPane.add(password);
		
		JLabel lblUserName = new JLabel("Username:");
		lblUserName.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblUserName.setBounds(449, 121, 85, 14);
		desktopPane.add(lblUserName);
		
		username = new JTextField();
		username.setBounds(556, 119, 237, 20);
		desktopPane.add(username);
		username.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password:");
		lblPassword.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblPassword.setBounds(449, 179, 97, 14);
		desktopPane.add(lblPassword);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.setForeground(Color.BLUE);
		btnLogin.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnLogin.setBackground(Color.WHITE);
		btnLogin.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent ae) {
				if (username.getText().trim().isEmpty() && password.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Please enter username and password");
				}

				else if (ae.getSource() == btnLogin) {

					LoginLibs user = new LoginLibs();
					user.setUsername(username.getText());
					user.setPassword(password.getText());
					
					user = new JDBCLogin().login(user);
					Global.currentUser=user;
					if (user.getCustid() > 0) {
//						
						JOptionPane.showMessageDialog(null, "Welcome to Luton Hotel");
						
						if (user.getCustomertype().equals("customer")) {
							 JDesktopPane desktopPane = getDesktopPane();
							BookingForm bf= new BookingForm();
							desktopPane.add(bf);
							bf.setVisible(true);
							dispose();
							
						} else if (user.getCustomertype().equals("receptionist")) {
							JDesktopPane desktopPane = getDesktopPane();
							Admins a= new Admins();
							desktopPane.add(a).setVisible(true);
							dispose();
						} 
					} else {

						JOptionPane.showMessageDialog(null, "Incorrect Username and password");
					}

				}
			}
//			public void actionPerformed(ActionEvent e) {
//				 
//			try {
//					User u = new User();
//					u.setUsername(username.getText());
//					u.setPassword(password.getText());
//					BLUser bl = new BLUser();
//					bl.setUser1(u);
//					 
//					if(bl.Login()) {
//						 JOptionPane.showMessageDialog(null, "login successful");
//			             JDesktopPane desktopPane = getDesktopPane();
//			             BookingForm f1 = new BookingForm();
//			             desktopPane.add(f1);//add f1 to desktop pane
//			             f1.setVisible(true);
//			             Login.this.dispose();
//			            
//			             
//					}
//					else {
//						JOptionPane.showMessageDialog(null,"  Enter correct username and password");
//						 
//					}
//					
//			      }catch (InputException e1) {
//						JOptionPane.showMessageDialog(null,e1.getMessage());
//			
//				} catch (Exception e1) {
//					JOptionPane.showMessageDialog(null,e1.getMessage());
////					e1.printStackTrace();
//				}
//				 
//				
//			}

		});
				/*try {
				// Load the class
				Class.forName("com.mysql.cj.jdbc.Driver");
				// Create the connection
				Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/user",
						"root","");
				// In case of insert statement this is done to read the inserted id
				String generatedColumns[] = { "id" };
				// create the query
				String query = "INSERT INTO Customer(Username, Password) VALUES(?,?)";
				// create the statement
				PreparedStatement statement = conn.prepareStatement(query, generatedColumns);
				// set the parameters
				statement.setString(1, username.getText());
				statement.setString(2, password.getText());
				// execute the query
				int noOfUpdate = statement.executeUpdate();
				// if data is inserted it returns 1
				if (noOfUpdate > 0) {
					// Read the result of returned data
					ResultSet rs = statement.getGeneratedKeys();
					// data is read one row at a time
					if (rs.next()) {
						// Read the exact field
						int id = rs.getInt(1);
						 
						 
					}
				}
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, ex);
			
		}
	});*/
	
	//desktopPane.add(btnLogin);
	 
	 
                    



				 
				
					 
	 
		btnLogin.setBounds(560, 216, 89, 23);
		desktopPane.add(btnLogin);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.setForeground(Color.BLUE);
		btnCancel.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnCancel.setBackground(Color.WHITE);
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnCancel.setBounds(707, 216, 89, 23);
		desktopPane.add(btnCancel);
		
		JLabel lblCreateAccount = new JLabel("Create a new account ?");
		lblCreateAccount.setForeground(Color.CYAN);
		lblCreateAccount.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblCreateAccount.setBounds(592, 250, 191, 14);
		desktopPane.add(lblCreateAccount);
		
		JButton btnRegisteration = new JButton("Registeration");
		btnRegisteration.setForeground(Color.BLUE);
		btnRegisteration.setBackground(Color.WHITE);
		btnRegisteration.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnRegisteration.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				RegistrationForm ho= new RegistrationForm ();
				desktopPane.add(ho);
				ho.setVisible(true);
				
			}
		});
		btnRegisteration.setBounds(608, 291, 158, 23);
		desktopPane.add(btnRegisteration);
		
		JLabel lblImage = new JLabel("");
		lblImage.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\Yon.jpg"));
		lblImage.setBounds(0, 0, 1354, 719);
		desktopPane.add(lblImage);

	}
}
