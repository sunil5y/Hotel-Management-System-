package BusinessLayer;

import Model.User;
import java.util.ArrayList;
import DatabaseLayer.DLUser;
import Helper.InputException;

public class BLUser {
	
	User user;

	public BLUser() {
		this.user = new User();
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user)throws InputException {
		this.user = user;
		try {
			if(this.validateUser(user)) {
				this.user = user;
			}
		}catch(InputException e) {
			//e.printStackTrace();
		}
	}
		public void setUser1(User user)throws InputException {
			this.user = user;
			try {
				if(this.validateUser1(user)) {
					this.user = user;
				}
			}catch(InputException ex) {
				throw ex;
			}
	}
		private boolean validateUser1(User User) throws InputException {
			if(user.getUsername()== null || user.getUsername().length()==0){
					throw new InputException("Username and password cannot be empty.'");
			}
			if(user.getPassword()== null||user.getPassword().length()==0 ){
				throw new InputException(" Password cannot be empty.'");
			}
			return true;
		}
			
		
	
	private boolean validateUser(User user) throws InputException {
		if(user.getName()== null || user.getName().length()==0){
				throw new InputException(" Name cannot be empty.'");
		}
		if(user.getAddress()== null||user.getAddress().length()==0 ){
			throw new InputException("User address  cannot be empty.'");
		}
		if(user.getMobile()==null||user.getMobile().length()==0) {
			throw new InputException("User Mobile  cannot be empty.'");
		}
		if(user.getPassword()==null||user.getPassword().length()==0) {
			throw new InputException("User Password  cannot be empty.'");
		}
		if(user.getCreditcard()==null||user.getCreditcard().length()==0) {
			throw new InputException("User CreditCard  cannot be empty.'");
		}
		if(user.getEmail()==null||user.getEmail().length()==0) {
			throw new InputException("User Email  cannot be empty.'");
		}
		if(user.getCustomerType()==null||user.getCustomerType().length()==0) {
			throw new InputException("User Email  cannot be empty.'");
		}
	//	if(user.getCompanyName()==null||user.getCompanyName().length()==0) {
			//throw new InputException(" CompanyName  cannot be empty.'");
		//}
		 
		 
		return true;
	}
	// save the user, update the user, delete the user, getUserList
	public User save() throws Exception {
		//this function saves the user detail to database and returns the user object after saving
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.save();
		} catch (Exception e) {
			throw e;
		}
	}
	public User update() throws Exception {
		//this function saves the user detail to database and returns the user object after saving
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.update();
		} catch (Exception e) {
			throw e;
		}
	}
	public User delete() throws Exception {
		//this function saves the user detail to database and returns the user object after saving
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.delete();
		} catch (Exception e) {
			throw e;
		}
	}
	public boolean Login() throws Exception {
		//this function login the user detail to database and returns the user object after saving
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.Login();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public ArrayList<User> getAllUser(String[] keys, String[] values) throws Exception{
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.getAllUser();
		}catch(Exception e) {
			throw e;
		}
	}
	public ArrayList<User> searchUser(String[] keys, String[] values) throws Exception{
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.searchUser(keys, values);
		}catch(Exception e) {
			throw e;
		}
	}
	/*public ArrayList<User> loginUser(String[] keys, String[] values) throws Exception{
		try {
			DLUser dlUser = new DLUser(this.user);
			return dlUser.LoginUser(keys, values);
		}catch(Exception e) {
			throw e;
		}*/
	//}
	

}
