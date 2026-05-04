 package Frontend;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Admins extends JInternalFrame {

	/*s
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admins frame = new Admins();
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
	public Admins() {
		setIconifiable(true);
		setClosable(true);
		setMaximizable(true);
		setTitle("Luton Hotel");
		setBounds(100, 100, 1116, 575);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		JButton btnViewbooking = new JButton("CheckOut");
		btnViewbooking.setForeground(Color.BLUE);
		btnViewbooking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 CheckOut form = new CheckOut();
				desktopPane.add(form);
				form.setVisible(true);
			}
			});
		
		JButton btnNewButton = new JButton("View Booking");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JDesktopPane desktopPane = getDesktopPane();
	             BookingDetails f1 = new BookingDetails();
	            
	             desktopPane.add(f1);//add f1 to desktop pane
	             f1.setVisible(true);
				
			}
		});
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton.setBounds(533, 354, 223, 55);
		desktopPane.add(btnNewButton);
		btnViewbooking.setBackground(Color.WHITE);
		btnViewbooking.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnViewbooking.setBounds(533, 264, 223, 55);
		desktopPane.add(btnViewbooking);
		
		JLabel lblAdmin = new JLabel("Admin");
		lblAdmin.setFont(new Font("Times New Roman", Font.BOLD, 24));
		lblAdmin.setForeground(Color.WHITE);
		lblAdmin.setBounds(607, 42, 111, 30);
		desktopPane.add(lblAdmin);
		
		JButton btnAddCustomer = new JButton("Check IN");
		btnAddCustomer.setForeground(Color.BLUE);
		btnAddCustomer.setBackground(Color.WHITE);
		btnAddCustomer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CheckIn ho= new CheckIn ();
				desktopPane.add(ho);
				ho.setVisible(true);
				
			}
		});
		btnAddCustomer.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnAddCustomer.setBounds(533, 186, 223, 50);
		desktopPane.add(btnAddCustomer);
		
		JButton btnManageRoom = new JButton("ManageRoom");
		btnManageRoom.setForeground(Color.BLUE);
		btnManageRoom.setBackground(Color.WHITE);
		btnManageRoom.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 
				  JDesktopPane desktopPane = getDesktopPane();
		             AddRooms f1 = new AddRooms();
		             desktopPane.add(f1);//add f1 to desktop pane
		             f1.setVisible(true);
		             
		            
				
				
			}
		});
		btnManageRoom.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnManageRoom.setToolTipText("Manage Room");
		btnManageRoom.setBounds(533, 107, 223, 50);
		desktopPane.add(btnManageRoom);
		
		JLabel lblImage = new JLabel("");
		lblImage.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblImage.setForeground(Color.BLUE);
		lblImage.setToolTipText("");
		lblImage.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\map.jpg"));
		lblImage.setBounds(0, 0, 1195, 708);
		desktopPane.add(lblImage);

	}
}
