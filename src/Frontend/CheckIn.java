
package Frontend;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import com.toedter.calendar.JDateChooser;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CheckIn extends JFrame {

private JPanel contentPane;
private JTextField tfbookingid;
private JTextField tfcustomername;
private JTextField tfroomno;
private JTable table;
private JDateChooser dateChooser ;

/**
* Launch the application.
*/
public static void main(String[] args) {
EventQueue.invokeLater(new Runnable() {
public void run() {
try {
CheckIn frame = new CheckIn();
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
public CheckIn() {
setTitle("Check In ");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setBounds(100, 100, 765, 491);
contentPane = new JPanel();
contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
setContentPane(contentPane);
contentPane.setLayout(null);

JComboBox cbstatus = new JComboBox();
cbstatus.setFont(new Font("Tahoma", Font.PLAIN, 14));
cbstatus.setModel(new DefaultComboBoxModel(new String[] {"Confirm", "pending"}));
cbstatus.setBounds(10, 149, 137, 34);
contentPane.add(cbstatus);

JLabel lblNewLabel = new JLabel("Booking Id:");
lblNewLabel.setForeground(Color.WHITE);
lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblNewLabel.setBounds(10, 28, 137, 34);
contentPane.add(lblNewLabel);

JLabel lblCustomerName = new JLabel("Customer Name:");
lblCustomerName.setForeground(Color.WHITE);
lblCustomerName.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblCustomerName.setBounds(368, 28, 137, 27);
contentPane.add(lblCustomerName);

JLabel lblRoomNo = new JLabel("Room No:");
lblRoomNo.setForeground(Color.WHITE);
lblRoomNo.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblRoomNo.setBounds(178, 32, 137, 27);
contentPane.add(lblRoomNo);

JLabel lblCheckInDate = new JLabel("Check In Date:");
lblCheckInDate.setForeground(Color.WHITE);
lblCheckInDate.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblCheckInDate.setBounds(388, 104, 137, 27);
contentPane.add(lblCheckInDate);

JLabel lblBookingStatus = new JLabel("Booking Status:");
lblBookingStatus.setForeground(Color.WHITE);
lblBookingStatus.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblBookingStatus.setBounds(10, 111, 137, 27);
contentPane.add(lblBookingStatus);

JDateChooser dateChooser = new JDateChooser();
dateChooser.setBounds(500, 100, 137, 31);
contentPane.add(dateChooser);

tfbookingid = new JTextField();
tfbookingid.setBounds(0, 73, 137, 27);
contentPane.add(tfbookingid);
tfbookingid.setColumns(10);

tfcustomername = new JTextField();
tfcustomername.setColumns(10);
tfcustomername.setBounds(378, 66, 137, 27);
contentPane.add(tfcustomername);

tfroomno = new JTextField();
tfroomno.setColumns(10);
tfroomno.setBounds(167, 73, 137, 27);
contentPane.add(tfroomno);

JScrollPane scrollPane = new JScrollPane();
scrollPane.setBounds(190, 150, 561, 304);
contentPane.add(scrollPane);

table = new JTable();
table.addMouseListener(new MouseAdapter() {
@Override
public void mouseClicked(MouseEvent e) {

DefaultTableModel model = (DefaultTableModel) table.getModel();
int row = table.getSelectedRow();

String value1 = model.getValueAt(row,0).toString();
tfbookingid.setText(value1);
String value2 = model.getValueAt(row,2).toString();
tfcustomername.setText(value2);
String value3 = model.getValueAt(row,5).toString();
tfroomno.setText(value3);  
}
});
scrollPane.setViewportView(table);
show_table();

JButton btncheckin = new JButton("Check In");
btncheckin.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
String id = tfbookingid.getText();
String Cname = tfcustomername.getText();
String Rnumber = tfroomno.getText();    
SimpleDateFormat dformat = new SimpleDateFormat("yyyy-MM-dd");
String indate = dformat.format(dateChooser.getDate());
String Bookstatus = cbstatus.getSelectedItem().toString();

if( id.length()==0|| Cname.length()==0 || Rnumber.length()==0|| indate.length()==0 || Bookstatus.length()==0)  
{
JOptionPane.showMessageDialog(null,"All information are required");
return;
}

try
{

Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
String query = " UPDATE booking Set CheckIn=?, RoomNumber=?, Bookingstatus=? WHERE BookingID=?";

PreparedStatement stat= connection.prepareStatement(query);
stat.setString(1,indate);  
            stat.setString(2,Rnumber);          
            stat.setString(3,Bookstatus);            
            stat.setString(4,id);
           
            stat.executeUpdate();      
           
            JOptionPane.showMessageDialog( btncheckin ," Check In Confirmed!");  
           
              tfcustomername.setText("");
              tfbookingid.setText("");
              tfroomno.setText("");
  tfcustomername.requestFocus();          
 
  show_table();
 
  setVisible(false);
  CheckIn mbook =new CheckIn();
  mbook.setVisible(true);  
 

      connection.close();
   
              }
catch(Exception ex) {
ex.printStackTrace();  
}

}
});
btncheckin.setFont(new Font("Tahoma", Font.PLAIN, 17));
btncheckin.setBounds(10, 227, 137, 27);
contentPane.add(btncheckin);

JButton btnBack = new JButton("Back");
btnBack.setFont(new Font("Tahoma", Font.PLAIN, 17));
btnBack.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
//ReceptionistDashboard rd = new ReceptionistDashboard();
//rd.setVisible(true);
//dispose();
}
});
btnBack.setBounds(656, 0, 85, 37);
contentPane.add(btnBack);

JLabel lblNewLabel_1 = new JLabel("");
lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\dell\\Downloads\\u (2) (1) (2).jpg"));
lblNewLabel_1.setBounds(0, 0, 761, 472);
contentPane.add(lblNewLabel_1);
}

public void show_table() {
try {

Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
String query="select CheckIn, CheckOut, BookingStatus, CustomerName,RoomType ";
Statement stat = connection.createStatement();
ResultSet rset = stat.executeQuery(query);  

DefaultTableModel tmodel = (DefaultTableModel)table.getModel();
tmodel.setRowCount(0);
tmodel.setColumnCount(0);

tmodel.addColumn("BookingId");
tmodel.addColumn("CustomerName");
tmodel.addColumn("CheckIn");
tmodel.addColumn("RoomType");
tmodel.addColumn("Bookingtatus");

while(rset.next()) {
tmodel.addRow( new Object[] { rset.getString(1),rset.getString(2), rset.getString(3), rset.getString(4), rset.getString(5),rset.getString(6),rset.getString(7)});
};


connection.close();

} catch (Exception e) {
JOptionPane.showMessageDialog(null, e);
}

}

}