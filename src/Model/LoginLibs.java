package Model;

public class LoginLibs {
	int custid;
	
String name;
String address;
String email;
String password;
String username;
String mobile;
String creditcardname;
String customertype;

public LoginLibs() {
	super();
	this.custid = 0;
	this.name = "";
	this.address = "";
	this.email = "";
	this.password = "";
	this.username = "";
	this.mobile = "";
	this.creditcardname = "";
	this.customertype="";
}
public String getCustomertype() {
	return customertype;
}
public void setCustomertype(String customertype) {
	this.customertype = customertype;
}
public LoginLibs(int custid, String name, String address, String email, String password, String username, String mobile,
		String creditcardname,String customertype) {
	super();
	this.custid = custid;
	this.name = name;
	this.address = address;
	this.email = email;
	this.password = password;
	this.username = username;
	this.mobile = mobile;
	this.creditcardname = creditcardname;
}

public int getCustid() {
	return custid;
}
public void setCustid(int custid) {
	this.custid = custid;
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
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}
public String getMobile() {
	return mobile;
}
public void setMobile(String mobile) {
	this.mobile = mobile;
}
public String getCreditcardname() {
	return creditcardname;
}
public void setCreditcardname(String creditcardname) {
	this.creditcardname = creditcardname;
}

}
