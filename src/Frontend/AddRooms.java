 package Frontend;

import java.awt.EventQueue;



import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JSpinner;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;


import BusinessLayer.BLRoom;
import Helper.InputException;
import Model.JDBCRoom;
import Model.Room;
import Model.roomlibs;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Vector;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;
public class AddRooms extends JInternalFrame {
	DefaultTableModel model;
	private JComboBox roomtype;
	private JComboBox RoomStatus;
	private JComboBox roomno;
	Object[]columnsName;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddRooms frame = new AddRooms();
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
	public AddRooms() {
		setMaximizable(true);
		setIconifiable(true);
		setClosable(true);
		setBounds(100, 100, 1186, 468);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		desktopPane.setLayout(null);
		
	
	
	
		columnsName = new Object[4];
		columnsName[0] = "Room ID";
		columnsName[1] = "Room Type";
		columnsName[2] = "Rate";
		columnsName[3]="RoomStatus";
	
		JLabel lblNewLabel_1 = new JLabel("Allocate Room");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 14));
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setBounds(36, 11, 113, 14);
		desktopPane.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("check room");
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				
				
				
			}
		});
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(225, 101, 621, 285);
		desktopPane.add(scrollPane);
		
		table = new JTable();
		model = (DefaultTableModel) table.getModel();
		model.setColumnIdentifiers(columnsName);
		scrollPane.setViewportView(table);
		btnNewButton.setBounds(370, 24, 139, 23);
		desktopPane.add(btnNewButton);
		update();
		JLabel RoomNo = new JLabel("");
		RoomNo.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\u (2) (1).jpg"));
		RoomNo.setLabelFor(this);
		RoomNo.setVerticalAlignment(SwingConstants.TOP);
		RoomNo.setBounds(10, 11, 1160, 394);
		desktopPane.add(RoomNo);
		
	 

	}
	private void update() {
		 JDBCRoom jdbc = new JDBCRoom();
			ArrayList select = jdbc.room_view();
			model.setRowCount(0);
			if (select.size() > 0) {
	            for (int i = 0; i < select.size(); i++) {
	                roomlibs tmp_person = (roomlibs) select.get(i);
	                
	                Vector tmpPerson = new Vector();
	                
	                tmpPerson.add(tmp_person.getRoomno());
	                tmpPerson.add(tmp_person.getRoomtype());
	                tmpPerson.add(tmp_person.getRate());
	                tmpPerson.add(tmp_person.getRoomstatus());
	                
	                
	               
	                
	                model.addRow(tmpPerson);
	            }
	        }
	    }
	
}
