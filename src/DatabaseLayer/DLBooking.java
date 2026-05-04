 package DatabaseLayer;

import Model.Booking;
import Helper.DatabaseConnector;

import java.awt.print.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class DLBooking {
	private Booking booking;
	private DatabaseConnector db;
	private Connection connection;
	
	
	public DLBooking() throws Exception {
		this.booking = new Booking();
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}
	
	public DLBooking(Booking booking) throws Exception {
		this.booking = booking;
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	
	public Booking book() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			//String generatedColumns[] = {"BookingID"};
			// create the statement
			String query = "INSERT INTO booking(   CheckIn, CheckOut,RoomType,BookingStatus,CustomerName) VALUES(?,?,?,'pending',?)";
			PreparedStatement statement = this.connection.prepareStatement(query);
			/*String text = booking.getBookingDate() + " " +
			booking.getCheckIn() + " "+
			booking.getCheckOut();
			JOptionPane.showMessageDialog(null, text);*/
			
			//statement.setString(1, this.booking.getBookingDate());
			statement.setString(1, this.booking.getCheckIn());
			statement.setString(2, this.booking.getCheckOut());
			statement.setString(3, this.booking.getRoomType());
			statement.setString(4, this.booking.getCustomerName());
			statement.executeUpdate();
			//statement.setString(4, this.booking.getBookingStatus());
			 
			//statement1.setString(1, this.booking.Name());
			// execute the query
			
			
			return this.booking;
		}catch(Exception ex) {
			throw ex;
		}
	}
	/*public Booking save() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			String generatedColumns[] = {"BookingID"};
			// create the statement
			String query = "INSERT INTO booking( BookingDate, CheckIn, CheckOut,RoomType, BookingStatus,CustomerName) VALUES(DATE(Date(?),Date(?),Date(?),?,'pending',?)";
			PreparedStatement statement = this.connection.prepareStatement(query, generatedColumns);
			/*String text = booking.getBookingDate() + " " +
			booking.getCheckIn() + " "+
			booking.getCheckOut();
			JOptionPane.showMessageDialog(null, text);*/
			
			/*statement.setString(1, this.booking.getBookingDate());
			statement.setString(2, this.booking.getCheckIn());
			statement.setString(3, this.booking.getCheckOut());
			statement.setString(4, this.booking.getRoomType());
			statement.setString(5, this.booking.getCustomerName());
			statement.executeUpdate();
			//statement.setString(4, this.booking.getBookingStatus());
			 
			
			// execute the query
			/*int noOfUpdate = statement.executeUpdate();
			if(noOfUpdate>0) {
				ResultSet rs = statement.getGeneratedKeys();
				if(rs.next()) {
					int id = rs.getInt(1);
					 this.booking.setBookingId(id);
				}	
			}
			return this.booking;
		}catch(Exception ex) {
			throw ex;
		}
	}*/
	
	public Booking update() throws Exception {
		try {
			// create the statement
			String query = "UPDATE booking  SET  BookingStatus='Confirm'  WHERE BookingID=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.booking.getBookingStatus());
			 
			statement.setString(2, booking.getBookingID());
			// execute the query
			statement.executeUpdate();
			 JOptionPane.showMessageDialog(null, "Your data Has been updated. ");
             return this.booking;
         }catch (Exception ex) {
             JOptionPane.showMessageDialog(null, ex.getMessage());
         }
         return booking;
     }
	
	public void delete() throws Exception {
		try {
			// create the statement
			String query = "DELETE FROM booking WHERE BookingID=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			//statement.setString(1, booking.getBookingID());
			//statement.setString(1, this.booking.getBookingDate());
			statement.setString(1, this.booking.getCheckIn());
			statement.setString(2, this.booking.getCheckOut());
			statement.setString(3, this.booking.getCustomerName());
			statement.setString(4, this.booking.getRoomType());
			// execute the query
			statement.executeUpdate();
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Booking> getAllBooking() throws Exception {
		try {
			ArrayList<Booking> bookings = new ArrayList<Booking>();
			String query = "SELECT * FROM booking ORDER BY CustomerName";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Booking u = new Booking();
				u.setBookingID(rs.getString("BookingID"));
				 
				//u.setBookingDate(rs.getString("Address"));
				u.setBookingDate(rs.getString("BookingDate"));
				//u.setBookingDate(rs.getString("Room Number"));
				u.setCheckIn(rs.getString("CheckIn"));
				u.setCheckOut(rs.getString("CheckOut"));
				u.setBookingStatus(rs.getString("BookingStatus"));
				u.setCustomerName(rs.getString("CustomerName"));
				u.setRoomType(rs.getString("RoomType"));
				
				 
				bookings.add(u);
			}
			return bookings;
		}
		catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Booking> searchBooking(String[] keys, String[] values) throws Exception{
		// SELECT * FROM Booking WHERE name LIKE '%Hari%' AND address LIKE '%PCPS%' ;
		ArrayList<Booking> bookings = new ArrayList<Booking>();
		try {
			int keyLength = keys.length;
			String where = "";
			for(int i=0; i<keyLength; ++i) {
				if(i==0) {
					where = where+" WHERE "+ keys[i]+" LIKE '%"+values[i]+"%' ";
				}else {
					where = where+" AND "+ keys[i]+" LIKE '%"+values[i]+"%' ";
				}
			}
			String query = "SELECT * FROM Booking"+where+" ORDER BY name";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Booking u = new Booking();
				u.setBookingID(rs.getString("id"));
				u.setBookingStatus(rs.getString("name"));
				 
				bookings.add(u);
			}
		} catch (SQLException e) {
			throw new Exception(e.getMessage());
		}
		return bookings;		
	}
 
	
}
