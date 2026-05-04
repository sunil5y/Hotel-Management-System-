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
import javax.swing.table.TableModel;
import javax.xml.crypto.Data;


import BusinessLayer.BLUser;
import DatabaseLayer.DLBooking;
import Helper.InputException;
import Model.Global;
import Model.JDBCBooking;
import Model.JDBCRoom;
import Model.User;
import Model.bookinglibs;
import Model.roomlibs;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import com.toedter.calendar.JDateChooser;
 
public class BookingDetails extends JInternalFrame {
	
	
	private JTable table;
	private JComboBox RoomType;
	DefaultTableModel model;
	private JTextField BookingStatus;
	private JTextField BookingDate;
	private JTextField CheckIn;
	private JTextField CheckOut;
	private JTextField bookingid;
	private JComboBox Bookstatus;
	private JTextField textField;
	private JTextField txt;
	JDateChooser checkin;
	JDateChooser checkout;
	Object[]columnsName;
	JComboBox status;
	
	


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookingDetails frame = new BookingDetails();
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
	public BookingDetails() {
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 1211, 546);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		JButton save = new JButton("Save");
		save.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				// ********Update Room Status**************
				roomlibs room = new roomlibs();

				int room_id1 = Integer.parseInt(txt.getText());

				room.setRoomno(room_id1);
				room.setRoomstatus("Booked");
				JDBCRoom jdbc1 = new JDBCRoom();
				boolean result1 = jdbc1.update(room);

				int cusid = Global.currentUser.getCustid();
//				
				String bookingtype1 = status.getSelectedItem().toString();
				int room_id = Integer.parseInt(txt.getText());
//
				bookinglibs booking = new bookinglibs();

				booking.setBookingid(cusid);
				booking.setRoomnum(room_id);
				booking.setBookingstatus(bookingtype1);

				JDBCBooking jdbc = new JDBCBooking();
				boolean result = jdbc.booking_update(booking);

				if (result == true) {
					update();
					JOptionPane.showMessageDialog(null, "The booking is confirmed successfully!");
				}

			}

		});
				
				 
	
		
		
		bookingid = new JTextField();
		bookingid.setBounds(127, 41, 157, 20);
		desktopPane.add(bookingid);
		bookingid.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("BookingID:");
		lblNewLabel_1.setBounds(48, 41, 89, 14);
		desktopPane.add(lblNewLabel_1);
		
		checkout = new JDateChooser();
		checkout.setDateFormatString("yyy,MM,dd");
		checkout.setBounds(449, 80, 175, 20);
		desktopPane.add(checkout);
		
		 checkin = new JDateChooser();
		checkin.setDateFormatString("yyy,MM,dd");
		checkin.setBounds(134, 80, 175, 20);
		desktopPane.add(checkin);
		
	
		
	
	
		save.setFont(new Font("Times New Roman", Font.BOLD, 14));
		save.setForeground(Color.BLUE);
		save.setBounds(856, 140, 89, 23);
		desktopPane.add(save);
		
		JLabel ListOfBooking = new JLabel("List Of Booking");
		ListOfBooking.setBounds(408, 0, 92, 14);
		desktopPane.add(ListOfBooking);
		
		JLabel lblRoomType = new JLabel("room no");
		lblRoomType.setBounds(33, 132, 92, 14);
		desktopPane.add(lblRoomType);
		
		JLabel lblCheckIn = new JLabel("Check in:");
		lblCheckIn.setBounds(48, 86, 71, 14);
		desktopPane.add(lblCheckIn);
		
		JLabel TxtCheckOut = new JLabel("Check Out:");
		TxtCheckOut.setBounds(347, 84, 92, 14);
		desktopPane.add(TxtCheckOut);

		
		
		JScrollPane scrollPane = new JScrollPane();
			
		
		scrollPane.setBounds(0, 176, 1195, 545);
		desktopPane.add(scrollPane);
		
		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			@Override
			
				public void mouseClicked(MouseEvent ae) {
					if (ae.getSource() == table) {

						try {
							int h2 = table.getSelectedRow();

							TableModel model = table.getModel();

							String name = model.getValueAt(h2, 0).toString();
							bookingid.setText(name);

							Date date = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(h2, 1));
							checkin.setDate(date);

							Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse((String) model.getValueAt(h2, 2));
							checkout.setDate(date2);

						} catch (Exception ex) {
							System.out.println("Erro" + ex.getMessage());
						}

					}

				}
			
		});
		
		
      
        columnsName = new Object[7];
		columnsName[0] = "Booking ID";
		columnsName[1] = "Check-In";
		columnsName[2] = "CheckOut";
		columnsName[3] = "Booking Type";
		columnsName[4] = "Room No";
		columnsName[5] = "Customer ID";
		columnsName[6] = "Status";
		model = (DefaultTableModel) table.getModel();
		model.setColumnIdentifiers(columnsName);
        
       
         
       
        
        scrollPane.setViewportView(table);

    
		
		table.setColumnSelectionAllowed(true);
		table.setCellSelectionEnabled(true);
		
		JButton Update = new JButton("Update");
		Update.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Update.setBackground(new Color(240, 255, 255));
		Update.setForeground(new Color(0, 191, 255));
		Update.setBounds(969, 140, 89, 23);
		desktopPane.add(Update);
		
	
		
		update();

		
		JButton Delete = new JButton("Delete");
		Delete.setFont(new Font("Times New Roman", Font.BOLD, 14));
		Delete.setForeground(new Color(255, 0, 0));
		
		
		Delete.setBounds(1068, 140, 89, 23);
		desktopPane.add(Delete);
		
		txt = new JTextField();
		txt.setColumns(10);
		txt.setBounds(127, 129, 157, 20);
		desktopPane.add(txt);
		
		 status = new JComboBox();
		status.setModel(new DefaultComboBoxModel(new String[] {"allocated"}));
		status.setBounds(449, 128, 97, 22);
		desktopPane.add(status);
		
		JLabel lblRoomStatus = new JLabel("room status");
		lblRoomStatus.setBounds(335, 132, 92, 14);
		desktopPane.add(lblRoomStatus);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\ggg.png"));
		lblNewLabel.setBounds(0, 0, 1195, 708);
		desktopPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setColumns(10);
		textField.setBounds(139, 129, 157, 20);
		desktopPane.add(textField);
		
		
	}
	public void update() {
		
			 JDBCBooking jdbc = new JDBCBooking();
				ArrayList select = jdbc.reception();
				model.setRowCount(0);
				if (select.size() > 0) {
		            for (int i = 0; i < select.size(); i++) {
		                bookinglibs tmp_person = (bookinglibs) select.get(i);
		                
		                Vector tmpPerson = new Vector();
		                
		                tmpPerson.add(tmp_person.getBookingid());
		                tmpPerson.add(tmp_person.getCheckin());
		                tmpPerson.add(tmp_person.getCheckout());
		                tmpPerson.add(tmp_person.getRoomtype());
		                tmpPerson.add(tmp_person.getRoomnum());
		                tmpPerson.add(tmp_person.getCustomerid());
		                tmpPerson.add(tmp_person.getBookingstatus());
		                
		               
		                
		                model.addRow(tmpPerson);
		            }
		        }
		    }
	
}
