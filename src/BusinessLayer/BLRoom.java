 package BusinessLayer;
import Model.Booking;
// This class uses the Room model to receive and send data to the database layer
// This class uses the Room model to receive data from the frontend layer
import Model.Room;

import java.util.ArrayList;

import DatabaseLayer.DLRoom;
import Helper.InputException;

public class BLRoom {
	Room room;
	
	public BLRoom() {
		this.room = new Room();
	}
	
	public Room getRoom() {
		return room;
	}
	public Room getRoom(Room room) {
		return room;
	}

	public void setRoom(Room room) throws InputException {
		try {
			if(this.validateRoom(room)) {
				this.room = room;
			}
		}catch(InputException ex) {
			throw ex;
		}
	}
	
	private boolean validateRoom(Room room) throws InputException {
		if(room.getRoomType() == null || room.getRoomType().length() == 0) {
			throw new InputException("Room name cannot be empty.");
		}
		if(room.getRoomNumber() == null || room.getRoomNumber().length() == 0) {
			throw new InputException("Room address cannot be empty.");
		}
		return true;
	}
	
	// save the Room, update the Room, delete the Room, getRoomList
	
	public Room save() throws Exception {
		// This function saves the Room detail to database and 
		// returns the Room object after saving
		try {
			DLRoom dlRoom = new DLRoom(this.room);
			return dlRoom.save();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public Room update() throws Exception {
		// This function saves the Room detail to database and returns the Room object after saving
		try {
			DLRoom dlRoom = new DLRoom(this.room);
			return dlRoom.update();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public void delete() throws Exception {
		// This function saves the Room detail to database and returns the Room object after saving
		try {
			DLRoom dlRoom = new DLRoom(this.room);
			dlRoom.delete();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public ArrayList<Room> getAllRoom() throws Exception {
		try {
			DLRoom dlRoom = new DLRoom(this.room);
			return dlRoom.getAllRoom();
		}catch(Exception e) {
			throw e;
		}
	}
	
	public ArrayList<Room> searchRoom(String[] keys, String[] values) throws Exception{
		try {
			DLRoom dlRoom = new DLRoom(this.room);
			return dlRoom.searchRoom(keys, values);
		}catch(Exception e) {
			throw e;
		}
	}
}
