package Model;

public class bookinglibs {
	int bookingid;
	String bookingdate;
	String checkin;
	String Checkout;
	String bookingstatus;
	String roomtype;
	int customerid;
	int roomnum;
	
	


	public bookinglibs() {

		this.bookingid = 0;
		this.bookingdate = "";
		this.checkin = "";
		this.Checkout = "";
		this.bookingstatus = "";
		this.roomtype = "";
		this.customerid=0;
		this.roomnum=0;
	}
	
	public bookinglibs(int bookingid, String bookingdate, String checkin, String checkout, String bookingstatus,
			String roomtype,int customerid,int roomnum) {
		
		this.bookingid = bookingid;
		this.bookingdate = bookingdate;
		this.checkin = checkin;
		this.Checkout = checkout;
		this.bookingstatus = bookingstatus;
		this.roomtype = roomtype;
		this.customerid= customerid;
		this.roomnum= roomnum;
	}
	
	public int getBookingid() {
		return bookingid;
	}
	public void setBookingid(int bookingid) {
		this.bookingid = bookingid;
	}
	public String getBookingdate() {
		return bookingdate;
	}
	public void setBookingdate(String bookingdate) {
		this.bookingdate = bookingdate;
	}
	public String getCheckin() {
		return checkin;
	}
	public void setCheckin(String checkin) {
		this.checkin = checkin;
	}
	public String getCheckout() {
		return Checkout;
	}
	public void setCheckout(String checkout) {
		Checkout = checkout;
	}
	public String getBookingstatus() {
		return bookingstatus;
	}
	public void setBookingstatus(String bookingstatus) {
		this.bookingstatus = bookingstatus;
	}
	public String getRoomtype() {
		return roomtype;
	}
	public void setRoomtype(String roomtype) {
		this.roomtype = roomtype;
	}
	public int getCustomerid() {
		return customerid;
	}

	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}

	public int getRoomnum() {
		return roomnum;
	}

	public void setRoomnum(int roomnum) {
		this.roomnum = roomnum;
	}
	
	

}
