  package Model;

public class Admin {
	private int AdminId;
	private String  name;
	private String  address;
	private String email;
	private String  Password;
	private String  Username;


public Admin() {
	this.AdminId = 0;
	this.name = "";
	this.address = "";
	this.email = "";
	this.Password = "";
	this.Username = "";
}


public Admin(int Id, String name, String address,String password,String username) {
	this.AdminId = Id;
	this.name = name;
	this.address = address;
	this.Password=password;
	this.Username=username;
	 
}


 
public int getAdminId() {
	return AdminId;
}


public void setAdminId(int adminId) {
	AdminId = adminId;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


public String getAddress() {
	return address;
}


public void setAddress(String address) {
	this.address = address;
}


public String getEmail() {
	return email;
}


public void setEmail(String email) {
	this.email = email;
}


public String getPassword() {
	return Password;
}


public void setPassword(String password) {
	this.Password = password;
}


public String getUsername() {
	return Username;
}


public void setUsername(String username) {
	this.Username = username;
}


public String toString () {
	 return "Admin ID: "+this.AdminId + " Name: "+this.name+" Address: "+this.address+" Email: "+this.email+" password: "+this.Password+" Username: "+this.Password;
}
}
