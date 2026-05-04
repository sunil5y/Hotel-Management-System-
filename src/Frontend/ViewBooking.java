 package Frontend;

import java.awt.EventQueue;



import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.xml.crypto.Data;

 
import BusinessLayer.BLUser;
import DatabaseLayer.DLBooking;
import Helper.InputException;
import Model.JDBCBooking;
//import Model.Booking;
import Model.User;
import Model.bookinglibs;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import java.awt.Desktop;

import com.toedter.calendar.JDateChooser;
 
public class ViewBooking extends JInternalFrame {
	
	
	private JTable table;
	private JComboBox RoomType;
	DefaultTableModel dm;
	private JTextField BookingStatus;
	private JTextField BookingDate;
	private JTextField CheckIn;
	private JTextField CheckOut;
	private JTable table_1;
	 JDesktopPane desktopPane;
	 
	
	


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewBooking frame = new ViewBooking();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	private void saveBooking() {
		// On click of the save button
		// Read data from the fields and store it in the model
		// Create an object of Business Layer and pass the model to business layer
		// Perform the required action from the business layer.
//		try {
//			Booking booking = new Booking();
//			booking.setBookingDate(BookingDate.getText());
//			booking.setCheckIn(CheckIn.getText());
//			booking.setCheckIn(CheckOut.getText());
//			booking.setBookingStatus(BookingStatus.getText());
//			booking.setCustomerName(CustomerName.getText());
//			booking.setRoomType(RoomType.getSelectedItem().toString());
//			
//			BLBooking blBooking = new BLBooking();
//			blBooking.setBooking(booking);
//			booking = blBooking.save();
//			 
//			
//		}
//		catch(InputException ex) {
//			JOptionPane.showMessageDialog(null, ex.getMessage());
//		}
//		catch(Exception ex) {
//			JOptionPane.showMessageDialog(null, ex.getMessage());
//		}
	}
	public void loadAllBooking() {
//		try {
//		 
//			BLBooking bl = new BLBooking();
////			ArrayList<Booking> bookings = bl.getAllBooking();
//			setTableData(bookings);
//		} catch (Exception e1) {
//			JOptionPane.showMessageDialog(null, e1.getMessage());
//		}
//	}
	}
	
//	private void setTableData(ArrayList<Booking> bookings) {
//		// Create the object array from arraylist and add to the table row
//		Object[] rowData = new Object[7];
//		// set the number of rows in table model to zero
//		model.setRowCount(0);
//		for(int i=0; i<bookings.size(); i++) {
//			rowData[0] = bookings.get(i).getBookingID();
//			rowData[1] = bookings.get(i).getBookingDate();
//			rowData[2] = bookings.get(i).getCheckIn();
//			rowData[3] = bookings.get(i).getCheckOut();
//			rowData[4] = bookings.get(i).getBookingStatus();
//			rowData[5] = bookings.get(i).getCustomerName();
//			rowData[6] = bookings.get(i).getRoomType();
//			
//			model.addRow(rowData);
//		}
//		table.setModel(model);
//	}
	 



	/**
	 * Create the frame.
	 */
	public ViewBooking() {
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 1211, 546);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		desktopPane.setLayout(null);
		
		JLabel ListOfBooking = new JLabel("list of bookings");
		ListOfBooking.setBounds(321, 55, 180, 29);
		ListOfBooking.setFont(new Font("Rockwell", Font.PLAIN, 25));
		desktopPane.add(ListOfBooking);
		
		
        
        
       
         
     

    
  dm=new DefaultTableModel();
		
		
		
		
		
		dm.addColumn("ID");
		dm.addColumn("Booking Date");
		dm.addColumn("Check In");
		dm.addColumn("Check Out");
		dm.addColumn("Room No");
		dm.addColumn("Booking Status");
		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(33, 165, 682, 277);
		desktopPane.add(scrollPane);
		
		table_1 = new JTable(dm);
		scrollPane.setViewportView(table_1);
		
		JButton btn = new JButton("bookingform");
		btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				BookingForm bf= new BookingForm();
				desktopPane.add(bf).setVisible(true);
				dispose();
				
			}
		});
		btn.setBounds(33, 39, 133, 23);
		desktopPane.add(btn);
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(0, 0, 1195, 708);
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\ggg.png"));
		desktopPane.add(lblNewLabel);
		loadtable();
		
		
	}
	public void loadtable() {
		
		JDBCBooking jdbc=new JDBCBooking();
		ArrayList a1=jdbc.view_all();
		if(a1.size()>0) {
			for(int i=0; i<a1.size(); i++) {
				bookinglibs booking=(bookinglibs) a1.get(i);
				Object [] tmp= {booking.getBookingid(),
						booking.getBookingdate(),
						booking.getCheckin(),
						booking.getCheckout(),
						booking.getRoomnum(),
						booking.getBookingstatus()
						
						
						};
				
				dm.addRow(tmp);
				
				
				
			}
			
		}
		}
}
