 package Model;

public class Room {
	private int RoomID;
	private String RoomType;
	private String RoomPrice;
	private String RoomNumber;
	private String RoomStatus;


public Room() {
	this.RoomID = 0;
	this.RoomType = "";
	this.RoomPrice = "";
	 
	this.RoomNumber = "";
}


public Room(int Id, String roomtype, String roomprice,String roomfloor,String roomno,String roomstatus) {
	this.RoomID = Id;
	this.RoomType = roomtype;
	this.RoomStatus =roomstatus;
	this.RoomPrice=roomprice;
	this.RoomNumber=roomno;
	 
}


 
public int getRoomID() {
	return RoomID;
}


public void setRoomID(int roomId) {
	RoomID = roomId;
}


public String getRoomType() {
	return RoomType;
}


public void setRoomType(String roomType) {
	RoomType = roomType;
}


public String getRoomPrice() {
	return RoomPrice;
}


public void setRoomPrice(String roomPrice) {
	RoomPrice = roomPrice;
}


public String getRoomFloor() {
	return RoomStatus;
}


public void setRoomFloor(String roomFloor) {
	RoomStatus = roomFloor;
}


public String getRoomNumber() {
	return RoomNumber;
}


public void setRoomNumber(String roomNumber) {
	RoomNumber = roomNumber;
}


public String getRoomStatus() {
	return RoomStatus;
}


public void setRoomStatus(String roomStatus) {
	RoomStatus = roomStatus;
}


public String toString () {
	 return "Room ID: "+this.RoomID + " RoomType: "+this.RoomType+" RoomPrice: "+this.RoomPrice+" chekin: "+this.RoomStatus+" roomfloor: "+this.RoomNumber;
}
}