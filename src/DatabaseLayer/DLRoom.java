 package DatabaseLayer;

import Model.Room;
import Helper.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DLRoom {
	private Room room;
	private DatabaseConnector db;
	private Connection connection;
	
	
	public DLRoom() throws Exception {
		this.room = new Room();
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}
	
	public DLRoom(Room room) throws Exception {
		this.room = room;
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}
	
	public Room save() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			String generatedColumns[] = {"RoomID"};
			// create the statement
			String query = "INSERT INTO room( RoomType, RoomPrice, RoomNumber, RoomStatus) VALUES(?,?,?,'Not Booked')";
			PreparedStatement statement = this.connection.prepareStatement(query, generatedColumns);
			statement.setString(1, this.room.getRoomType());
			statement.setString(2, this.room.getRoomPrice());
			statement.setString(3, this.room.getRoomNumber());
			 
			 
			
			// execute the query
			 
			return this.room;
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public Room update() throws Exception {
		try {
			// create the statement
			String query = "UPDATE Room  SET name=? , address=? WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.room.getRoomType());
			statement.setString(2, this.room.getRoomNumber());
			statement.setInt(3, room.getRoomID());
			// execute the query
			statement.executeUpdate();
			return this.room;
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public void delete() throws Exception {
		try {
			// create the statement
			String query = "DELETE FROM room WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setInt(1, room.getRoomID());
			// execute the query
			statement.executeUpdate();
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Room> getAllRoom() throws Exception {
		try {
			ArrayList<Room> rooms = new ArrayList<Room>();
			String query = "SELECT * FROM room";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Room u = new Room();
				u.setRoomID(rs.getInt("RoomID"));
				u.setRoomType(rs.getString(" RoomType"));
				u.setRoomPrice(rs.getString("RoomPrice"));
				u.setRoomNumber(rs.getString("RoomNumber"));
				u.setRoomStatus(rs.getString("RoomStatus"));
				
				rooms.add(u);
			}
			return rooms;
		}
		catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Room> searchRoom(String[] keys, String[] values) throws Exception{
		// SELECT * FROM Room WHERE name LIKE '%Hari%' AND address LIKE '%PCPS%' ;
		ArrayList<Room> rooms = new ArrayList<Room>();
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
			String query = "SELECT * FROM room"+where+" ORDER BY name";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Room u = new Room();
				u.setRoomID(rs.getInt("id"));
				u.setRoomType(rs.getString("name"));
				u.setRoomNumber(rs.getString("address"));
				rooms.add(u);
			}
		} catch (SQLException e) {
			throw new Exception(e.getMessage());
		}
		return rooms;		
	}

	 
}
