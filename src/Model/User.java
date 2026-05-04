package Model;

public class User {
	private int userId;
	private String name;
	private String address;
	private String password;
	private String username;
	private String Email;
	private String mobile;
	private String creditcard;
	private String CustomerType;
	private String CompanyName;
	










	


	public User() {
		this.userId = 0;
		this.name = "";
		this.address = "";
		this.password = "";
		this.username = "";
	}
	
	
	


	public User(int Id, String name, String address,String password,String username) {
		this.userId = Id;
		this.name = name;
		this.address = address;
		this.password=password;
		this.username=username;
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
	public int getUserId() {
		return userId;
	}
	public void setUserId(int Id) {
		this.userId = Id;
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
		return Email;
	}





	public void setEmail(String email) {
		Email = email;
	}





	public String getMobile() {
		return mobile;
	}





	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getCreditcard() {
		return creditcard;
	}





	public void setCreditcard(String creditcard) {
		this.creditcard = creditcard;
	}
	
	 public String getCustomerType() {
		return CustomerType;
	}





	public void setCustomerType(String CustomerType) {
		this.CustomerType = CustomerType;
	}



	public String getCompanyName() {
		return CompanyName;
	}





	public void setCompanyName(String companyName) {
		CompanyName = companyName;
	}




	public String toString () {
		 return "User ID: "+this.userId + " Name: "+this.name+" Address: "+this.address+" Password: "+this.password+" Username: "+this.username;
	 }

}
