 package BusinessLayer;
// This class uses the Admin model to receive and send data to the database layer
// This class uses the Admin model to receive data from the frontend layer
import Model.Admin;
import Model.User;

import java.util.ArrayList;

import DatabaseLayer.DLAdmin;
import Helper.InputException;

public class BLAdmin {
	Admin admin;
	
	public BLAdmin() {
		this.admin = new Admin();
	}
	
	public Admin getAdmin() {
		return admin;
	}

	 
	public void setAdmin(Admin admin)throws InputException {
		this.admin = admin;
		try {
			if(this.validateAdmin(admin)) {
				this.admin = admin;
			}
		}catch(InputException e) {
			e.printStackTrace();
		}
	}
	
	private boolean validateAdmin(Admin admin) throws InputException {
		if(admin.getUsername() == null || admin.getUsername().length() == 0) {
			throw new InputException("Admin Username name cannot be empty.");
		}
		if(admin.getPassword() == null || admin.getPassword().length() == 0) {
			throw new InputException("Admin Password cannot be empty.");
		}
		return true;
	}
	
	// save the Admin, update the Admin, delete the Admin, getAdminList
	
	public boolean save() throws Exception {
		// This function saves the Admin detail to database and 
		// returns the Admin object after saving
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			return dlAdmin.save();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public Admin update() throws Exception {
		// This function saves the Admin detail to database and returns the Admin object after saving
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			return dlAdmin.update();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public void delete() throws Exception {
		// This function saves the Admin detail to database and returns the Admin object after saving
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			dlAdmin.delete();
		} catch (Exception e) {
			throw e;
		}
	}
	public boolean Logins() throws Exception {
		// This function saves the Admin detail to database and 
		// returns the Admin object after saving
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			return dlAdmin.Logins();
		} catch (Exception e) {
			throw e;
		}
	}
	
	public ArrayList<Admin> getAllAdmin() throws Exception {
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			return dlAdmin.getAllAdmin();
		}catch(Exception e) {
			throw e;
		}
	}
	
	public ArrayList<Admin> searchAdmin(String[] keys, String[] values) throws Exception{
		try {
			DLAdmin dlAdmin = new DLAdmin(this.admin);
			return dlAdmin.searchAdmin(keys, values);
		}catch(Exception e) {
			throw e;
		}
	}
}

