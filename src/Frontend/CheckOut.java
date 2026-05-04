 package Frontend;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CheckOut extends JFrame {

private JPanel contentPane;
private JTextField tfbookingid;
private JTextField tfcustomername;
private JTextField tfroomno;
private JTable table;
private JComboBox cbout ;

/**
* Launch the application.
*/
public static void main(String[] args) {
EventQueue.invokeLater(new Runnable() {
public void run() {
try {
CheckOut frame = new CheckOut();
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
public CheckOut() {
setTitle("Check Out");
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setBounds(100, 100, 765, 491);
contentPane = new JPanel();
contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
setContentPane(contentPane);
contentPane.setLayout(null);

JComboBox cbout = new JComboBox();
cbout.setModel(new DefaultComboBoxModel(new String[] {"Pending", "Comfirm"}));
cbout.setBounds(598, 121, 117, 27);
contentPane.add(cbout);

JLabel lblNewLabel = new JLabel("Booking Id:");
lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblNewLabel.setBounds(35, 47, 117, 32);
contentPane.add(lblNewLabel);

JLabel lblCustomerName = new JLabel("Customer Name:");
lblCustomerName.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblCustomerName.setBounds(35, 118, 127, 27);
contentPane.add(lblCustomerName);

JLabel lblRoomNo = new JLabel("Room No:");
lblRoomNo.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblRoomNo.setBounds(294, 50, 117, 27);
contentPane.add(lblRoomNo);

JLabel lblCheckInDate = new JLabel("Check Out Date:");
lblCheckInDate.setFont(new Font("Tahoma", Font.PLAIN, 15));
lblCheckInDate.setBounds(322, 119, 117, 27);
contentPane.add(lblCheckInDate);

JLabel lblBookingStatus = new JLabel("Booking Status:");
lblBookingStatus.setFont(new Font("Tahoma", Font.PLAIN, 17));
lblBookingStatus.setBounds(588, 83, 137, 27);
contentPane.add(lblBookingStatus);

JDateChooser dateChooser = new JDateChooser();
dateChooser.setBounds(431, 118, 117, 27);
contentPane.add(dateChooser);

tfbookingid = new JTextField();
tfbookingid.setBounds(135, 53, 117, 27);
contentPane.add(tfbookingid);
tfbookingid.setColumns(10);

tfcustomername = new JTextField();
tfcustomername.setColumns(10);
tfcustomername.setBounds(165, 121, 117, 27);
contentPane.add(tfcustomername);

tfroomno = new JTextField();
tfroomno.setColumns(10);
tfroomno.setBounds(431, 53, 117, 27);
contentPane.add(tfroomno);

JScrollPane scrollPane = new JScrollPane();
scrollPane.setBounds(182, 158, 561, 313);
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

JButton btncheckout = new JButton("Check Out");
btncheckout.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
String id = tfbookingid.getText();
String Cname = tfcustomername.getText();
String Rnumber = tfroomno.getText();    
SimpleDateFormat dformat = new SimpleDateFormat("yyyy-MM-dd");
String indate = dformat.format(dateChooser.getDate());
String Bookstatus = cbout.getSelectedItem().toString();

if( id.length()==0|| Cname.length()==0 || Rnumber.length()==0|| indate.length()==0 || Bookstatus.length()==0)  
{
JOptionPane.showMessageDialog(null,"All information are required");
return;
}

try
{

Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
String query = " UPDATE Booking Set CheckOut=?, RoomNumber=?, BookingStatus=? WHERE BookingId=?";

PreparedStatement stat= connection.prepareStatement(query);
            stat.setString(1,indate);  
            stat.setString(2,Rnumber);          
            stat.setString(3,Bookstatus);            
            stat.setString(4,id);
           
            stat.executeUpdate();      
           
           
            String query3 = " insert into bill(bookingid, paymentstatus) values(?,'UnPaid')";
            PreparedStatement st2= connection.prepareStatement(query3);
            st2.setString(1, id);  
            st2.executeUpdate();
           
            JOptionPane.showMessageDialog( btncheckout ," Check Out Confirmed!");  
           
              tfcustomername.setText("");
              tfbookingid.setText("");
              tfroomno.setText("");
  tfcustomername.requestFocus();          
 
  show_table();
 
 // InvoicePage ip = new InvoicePage();
//ip.setVisible(true);
//dispose();  
 

      connection.close();
   
              }
catch(Exception ex) {
ex.printStackTrace();  
}

}
});
btncheckout.setFont(new Font("Tahoma", Font.PLAIN, 15));
btncheckout.setBounds(35, 179, 117, 32);
contentPane.add(btncheckout);

JButton btnBack = new JButton("Back");
btnBack.setFont(new Font("Tahoma", Font.PLAIN, 17));
btnBack.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
//ReceptionistDashboard rd = new ReceptionistDashboard();
//rd.setVisible(true);
//dispose();
}
});
btnBack.setBounds(639, 10, 85, 27);
contentPane.add(btnBack);
show_table();

JLabel lblNewLabel_1 = new JLabel("");
lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\User\\Downloads\\pexels-laura-meinhardt-13476143.jpg"));
lblNewLabel_1.setBounds(0, 0, 751, 454);
contentPane.add(lblNewLabel_1);
}
public void show_table() {
try {

Class.forName("com.mysql.cj.jdbc.Driver");
Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
String query=" select b.bookingid,c.customerid, c.fullname, b.checkoutdate, b.roomtype, b.roomnum, b.bookingstatus from booking b, customer c where b.customerid = c.customerid and  (bookingstatus='CheckedIn' or bookingstatus='CheckedOut') ";
Statement stat = connection.createStatement();
ResultSet rset = stat.executeQuery(query);  

DefaultTableModel tmodel = (DefaultTableModel)table.getModel();
tmodel.setRowCount(0);
tmodel.setColumnCount(0);

tmodel.addColumn("BookingId");
tmodel.addColumn("Customerid");
tmodel.addColumn("CustomerName");
tmodel.addColumn("CheckinDate");
tmodel.addColumn("RoomType");
tmodel.addColumn("RoomNumber");
tmodel.addColumn("BookingSstatus");

while(rset.next()) {
tmodel.addRow( new Object[] { rset.getString(1),rset.getString(2), rset.getString(3), rset.getString(4), rset.getString(5),rset.getString(6),rset.getString(7)});
};


connection.close();

} catch (Exception e) {
JOptionPane.showMessageDialog(null, e);
}

}
}