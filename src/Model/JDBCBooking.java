package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class JDBCBooking {
	
	
	public boolean insert (bookinglibs booking) {
		Connection conn;
		PreparedStatement pstat;
		boolean result=false;
		String sql="INSERT INTO booking(BookingDate, CheckIn, CheckOut, BookingStatus, RoomType, CustomerID) VALUES (?,?,?,?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
			
			pstat=conn.prepareStatement(sql);
			
			
			pstat.setString(1, booking.getBookingdate());
			pstat.setString(2, booking.getCheckin());
			pstat.setString(3, booking.getCheckout());
			pstat.setString(4, booking.getBookingstatus());
			pstat.setString(5, booking.getRoomtype());
			pstat.setInt(6, booking.getCustomerid());

			
			
			pstat.executeUpdate();
			
			conn.close();
			pstat.close();
			result=true;
		}
		catch(Exception ex) {
			System.out.println("Error"+ex.getMessage());
		}
		return result;
		
	}

	
	
	
	
	
	public ArrayList view_all() {
		Connection conn;
		PreparedStatement pstat;
		ResultSet rs;
		ArrayList a1=new ArrayList();
		String sql="SELECT * FROM booking Where CustomerID=?";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
			
			pstat=conn.prepareStatement(sql);
			pstat.setInt(1, Global.currentUser.getCustid());
			rs=pstat.executeQuery();
			
			while(rs.next()) {
				bookinglibs booking=new bookinglibs(rs.getInt("BookingID"),
						rs.getString("BookingDate"),
						rs.getString("CheckIn"),
						rs.getString("CheckOut"),
						rs.getString("BookingStatus"),
						rs.getString("RoomType"),
						rs.getInt("CustomerID"),
						rs.getInt("Roomnumber")
						);
				
				a1.add(booking);
				
			}
			
			
		}
		catch(Exception ex) {
			System.out.println("Error"+ex.getMessage());
		}
		return a1;
		
	}
	
//	
//	
	public ArrayList reception() {
		Connection conn;
		PreparedStatement pstat;
		ResultSet rs;
		ArrayList a1=new ArrayList();
		String sql="SELECT * FROM booking where BookingStatus='Pending'";
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","");
			
			pstat=conn.prepareStatement(sql);
			rs=pstat.executeQuery();
			
			while(rs.next()) {
				bookinglibs booking=new bookinglibs(rs.getInt("BookingID"),
						rs.getString("BookingDate"),
						rs.getString("CheckIn"),
						rs.getString("CheckOut"),
						rs.getString("BookingStatus"),
						rs.getString("RoomType"),
						rs.getInt("CustomerID"),
						rs.getInt("Roomnumber")
						);
				
				a1.add(booking);
				
			}
			
			
		}
		catch(Exception ex) {
			System.out.println("Error"+ex.getMessage());
		}
		return a1;
		
	}
	
	
	
public boolean booking_update(bookinglibs booking) {
		
		Connection conn;
		PreparedStatement pstat;
		boolean result1=false;
		String sql="UPDATE booking SET Roomnumber=?, BookingStatus=? WHERE BookingID=?";
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");
			
			pstat=conn.prepareStatement(sql);
			
			
			pstat.setInt(1, booking.getRoomnum());
			pstat.setString(2, booking.getBookingstatus());
			pstat.setInt(3, booking.getBookingid());
			
			
			pstat.executeUpdate();
			conn.close();
			pstat.close();
			result1=true;
			
		}
		catch(Exception ex) {
			System.out.println("Error"+ex.getMessage());
		}
		return result1;
	}

}