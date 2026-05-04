package Frontend;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.JButton;

public class Payment extends JInternalFrame {
	private JTextField Customername;
	private JTable table;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Payment frame = new Payment();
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
	public Payment() {
		setBounds(100, 100, 578, 364);
		
		JDesktopPane desktopPane = new JDesktopPane();
		getContentPane().add(desktopPane, BorderLayout.CENTER);
		
		textField = new JTextField();
		textField.setBounds(154, 212, 143, 20);
		desktopPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("RoomPrice");
		lblNewLabel_5.setForeground(Color.WHITE);
		lblNewLabel_5.setBounds(55, 215, 72, 14);
		desktopPane.add(lblNewLabel_5);
		
		JButton btnNewButton_1 = new JButton("Genarate Bill");
		btnNewButton_1.setBounds(221, 251, 135, 23);
		desktopPane.add(btnNewButton_1);
		
		JButton btnNewButton = new JButton("CheckOut");
		btnNewButton.setBounds(86, 251, 89, 23);
		desktopPane.add(btnNewButton);
		
		table = new JTable();
		table.setBounds(342, 44, 210, 201);
		desktopPane.add(table);
		
		JLabel lblNewLabel_4 = new JLabel("CheckOut Form");
		lblNewLabel_4.setForeground(Color.WHITE);
		lblNewLabel_4.setBounds(201, 11, 117, 14);
		desktopPane.add(lblNewLabel_4);
		
		JLabel customername = new JLabel("Customer Name:");
		customername.setForeground(Color.WHITE);
		customername.setBounds(55, 44, 135, 14);
		desktopPane.add(customername);
		
		Customername = new JTextField();
		Customername.setBounds(154, 41, 143, 20);
		desktopPane.add(Customername);
		Customername.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Checkin:");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setBounds(55, 92, 83, 14);
		desktopPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CheckOut:");
		lblNewLabel_1.setForeground(Color.WHITE);
		lblNewLabel_1.setBounds(55, 130, 83, 14);
		desktopPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("RoomType");
		lblNewLabel_2.setForeground(Color.WHITE);
		lblNewLabel_2.setBounds(55, 175, 83, 14);
		desktopPane.add(lblNewLabel_2);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(154, 86, 143, 20);
		desktopPane.add(dateChooser);
		
		JDateChooser dateChooser_1 = new JDateChooser();
		dateChooser_1.setBounds(154, 130, 143, 20);
		desktopPane.add(dateChooser_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Single", "Double", "Twin"}));
		comboBox.setBounds(154, 171, 143, 22);
		desktopPane.add(comboBox);
		
		JLabel lblNewLabel_3 = new JLabel(" ");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\k.jpg"));
		lblNewLabel_3.setBounds(0, 0, 562, 334);
		desktopPane.add(lblNewLabel_3);

	}
}
