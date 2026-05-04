 package Frontend;

import java.awt.EventQueue;  


import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import java.util.ArrayList;
import java.util.GregorianCalendar;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.JComboBox;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JDateChooser;


import DatabaseLayer.DLBooking;
import Helper.InputException;

//import Model.Booking;
import Model.Global;
import Model.JDBCBooking;
import Model.bookinglibs;


import javax.swing.JScrollPane;

public class BookingForm extends JInternalFrame {
	DefaultTableModel model;
	private JTextField roomtype;
	private JDateChooser bookeddate;
	private JDateChooser checkin;
	private JDateChooser checkout;
	DefaultTableModel dm;
	
	


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookingForm frame = new BookingForm();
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
	public BookingForm() {
		setTitle("Luton Hotel");
		setResizable(true);
		setIconifiable(true);
		setMaximizable(true);
		setClosable(true);
		setBounds(100, 100, 1019, 719);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		JButton btnNewButton_2 = new JButton("View Booking");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				  
				 
				 
				
				 JDesktopPane desktopPane = getDesktopPane();
	             ViewBooking f1 = new ViewBooking();
	             f1.loadAllBooking();
	             desktopPane.add(f1);//add f1 to desktop pane
	             f1.setVisible(true);
	             BookingForm.this.dispose();
	             dispose();
			}
		});
		
		JButton logout = new JButton("Logout");
		logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				 JDesktopPane desktopPane = getDesktopPane();
	             Login f1 = new Login();
	             desktopPane.add(f1);//add f1 to desktop pane
	             f1.setVisible(true);
			}
		});
		logout.setFont(new Font("Times New Roman", Font.BOLD, 14));
		logout.setForeground(Color.BLUE);
		logout.setBounds(247, 1, 89, 23);
		desktopPane.add(logout);
		
		JDateChooser bookeddate = new JDateChooser();
		bookeddate.setDateFormatString("yyyy-MM-dd");
		bookeddate.setBounds(607, 98, 253, 20);
		desktopPane.add(bookeddate);
		
		JDateChooser checkout = new JDateChooser();
		checkout.setDateFormatString("yyyy-MM-dd");
		checkout.setBounds(607, 151, 253, 20);
		desktopPane.add(checkout);
		
		JDateChooser checkin = new JDateChooser();
		checkin.setDateFormatString("yyyy-MM-dd");
		checkin.setBounds(607, 126, 253, 20);
		desktopPane.add(checkin);
		btnNewButton_2.setForeground(Color.BLUE);
		btnNewButton_2.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_2.setBounds(99, 0, 138, 23);
		desktopPane.add(btnNewButton_2);
		
		JButton home = new JButton("Home");
		home.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 Homepages home = new Homepages();
			        home.setVisible(true);
			        desktopPane.add(home);
				 
			}
		});
		home.setFont(new Font("Times New Roman", Font.BOLD, 14));
		home.setForeground(Color.BLUE);
		home.setBounds(0, 0, 89, 23);
		desktopPane.add(home);
		
		JLabel lblNewLabel_1 = new JLabel("Room Booking");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 18));
		lblNewLabel_1.setBounds(638, 32, 151, 14);
		desktopPane.add(lblNewLabel_1);
		
		JLabel bookingdate = new JLabel("Booking Date:");
		bookingdate.setForeground(Color.WHITE);
		bookingdate.setFont(new Font("Times New Roman", Font.BOLD, 14));
		bookingdate.setBounds(486, 101, 101, 14);
		desktopPane.add(bookingdate);
		
		JLabel Check_IN = new JLabel("Check in:");
		Check_IN.setForeground(Color.WHITE);
		Check_IN.setBackground(Color.WHITE);
		Check_IN.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Check_IN.setBounds(486, 126, 74, 14);
		desktopPane.add(Check_IN);
		
		JLabel lblCheckOut = new JLabel("Check Out:");
		lblCheckOut.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblCheckOut.setForeground(Color.WHITE);
		lblCheckOut.setBounds(486, 151, 90, 14);
		desktopPane.add(lblCheckOut);
		JLabel Room_Type = new JLabel("Room Type:");
		Room_Type.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Room_Type.setForeground(Color.WHITE);
		Room_Type.setBounds(486, 182, 101, 14);
		desktopPane.add(Room_Type);
		
		JComboBox roomtype = new JComboBox();
		//roomtype.setModel(new DefaultComboBoxModel(new String[] {"single", "Twin", "Double"}));
		roomtype.addItem("Single");
		roomtype.addItem("Twin");
		roomtype.addItem("Double");
		roomtype.setBounds(607, 178, 253, 22);
		desktopPane.add(roomtype);
		
		JButton btnNewButton = new JButton("Request Booking");
		 
		btnNewButton.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent ae) {
				
				if(ae.getSource()==btnNewButton) {
					


					int cusid=Global.currentUser.getCustid();
					String str1 = ((JTextField)checkin.getDateEditor().getUiComponent()).getText();
		            String str2 = ((JTextField)checkout.getDateEditor().getUiComponent()).getText();
		            String str3=((JTextField)bookeddate.getDateEditor().getUiComponent()).getText();		     
		            String roomt=roomtype.getSelectedItem().toString();
		            
		            
		            
		            
		                   
		            bookinglibs booking=new bookinglibs();
		            
		            booking.setCustomerid(cusid);
		            booking.setBookingdate(str3);
		            booking.setCheckin(str1);
		            booking.setCheckout(str2);
		            booking.setRoomtype(roomt);
		            booking.setBookingstatus("Pending");
		            
		            
		            
		            JDBCBooking jdbc=new JDBCBooking();
		            boolean result=jdbc.insert(booking);
		            
		            if(result==true) {
		            	
		            	JOptionPane.showMessageDialog(null, "The booking is requested successfully!");
		            }

				
				}
			}
				
			
		
	
		});
		
//			public void actionPerformed(ActionEvent e) {
//				  try {
//					  Booking book= new Booking();
//					  //SimpleDateFormat  dformat=new SimpleDateFormat("yyyy-MM-dd");
//	                    book.setBookingDate(bookeddate.getDate().toString());
//	                	book.setCheckIn(checkin.getDate().toString());
//	                	book.setCheckOut(checkout.getDate().toString());
//	                	book.setCustomerName( CustName.getText());
//	                	book. setRoomType (roomtype.getSelectedItem().toString()); 
//	                	  
//
//	                	BLBooking st= new BLBooking();
//	                	st.setBooking(book);
//	                	st.book();
// 
//	                	 
//	                	
//						
//						JOptionPane.showMessageDialog(null,"success");
//					
//					} catch (InputException e1) {
//						JOptionPane.showMessageDialog(null,e1.getMessage());
//						 
//						//e1.printStackTrace();
//					} catch (Exception e1) {
//						 JOptionPane.showMessageDialog(null,e1.getMessage());
//						//e1.printStackTrace();
//					}
//	                
//				/*try {
//					Class.forName("com.mysql.cj.jdbc.Driver");
//					Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
//					String query="INSERT INTO booking( BookingDate, CheckIn, CheckOut,RoomType,BookingStatus) VALUES(?,?,?,?,'pending')";
//					 java.sql.Statement stat = connection.createStatement();
//					ResultSet rset =  stat.executeQuery(query);
//					
//					DefaultTableModel model = (DefaultTableModel)table.getModel();
//					model.setRowCount(0);
//					 
//					model.addColumn("Booking Date");
//					model.addColumn("CheckIn");
//					model.addColumn("CheckOut");
//					model.addColumn("Room Type");
//					 
//					model.addColumn("BookingStatus");
//					while(rset.next()) {
//						model.addRow( new Object[] { rset.getString(1), rset.getString(2), rset.getString(3), rset.getString(4), rset.getString(5) });
//					}
//					
//					connection.close();
//				} catch (Exception ex) {
//					JOptionPane.showMessageDialog(null, ex);
//				}
//				 ViewBooking bd = new ViewBooking ();
//					desktopPane.add(bd);
//					bd.setVisible(true);
//				*/
//			}
//			
//		});

		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setBackground(Color.WHITE);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton.setBounds(492, 264, 151, 23);
		desktopPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Cancel Booking");
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnNewButton_1.setBackground(Color.WHITE);
		btnNewButton_1.setBounds(670, 264, 151, 23);
		desktopPane.add(btnNewButton_1);
		
		
		model =new DefaultTableModel();
		Object[] column= {"Customer Name","Booking Date","Check in"," Check Out"," Room Type","Room Price", "Booking Status"};
		model.setColumnIdentifiers(column);
		
		JLabel customer = new JLabel("New label");
		customer.setText(Global.currentUser.getName());
		customer.setBounds(346, 6, 74, 14);
		desktopPane.add(customer);
//		loadtable();
		
		JButton Delete = new JButton("Delete");
		Delete.setForeground(Color.RED);
		Delete.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Delete.setBounds(680, 563, 89, 23);
		desktopPane.add(Delete);
		
		JButton save = new JButton("Save");
		save.setForeground(Color.BLUE);
		save.setFont(new Font("Times New Roman", Font.BOLD, 14));
		save.setBounds(468, 563, 89, 23);
		desktopPane.add(save);
		
		JButton Update = new JButton("Update");
		Update.setForeground(new Color(0, 191, 255));
		Update.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Update.setBackground(new Color(240, 255, 255));
		Update.setBounds(581, 563, 89, 23);
		desktopPane.add(Update);
		JLabel Dashboard = new JLabel("");
		Dashboard.setForeground(Color.BLUE);
		Dashboard.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\sav.jpg"));
		Dashboard.setBounds(0, 0, 1920, 719);
		desktopPane.add(Dashboard);

	}

}

