 package DatabaseLayer;

import Model.Admin;
import Helper.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DLAdmin {
	private Admin admin;
	private DatabaseConnector db;
	private Connection connection;
	
	
	public DLAdmin() throws Exception {
		this.admin = new Admin();
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}
	
	public DLAdmin(Admin admin) throws Exception {
		this.admin = admin;
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}

	public Admin getAdmin() {
		return admin;
	}

	public void setAdmin(Admin admin) {
		this.admin = admin;
	}
	
	public boolean save() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			String generatedColumns[] = {"id"};
			// create the statement
			String query = "INSERT INTO Admin(name, address) VALUES(?,?)";
			PreparedStatement statement = this.connection.prepareStatement(query, generatedColumns);
			statement.setString(1, this.admin.getName());
			statement.setString(2, this.admin.getAddress());
			// execute the query
			int noOfUpdate = statement.executeUpdate();
			if(noOfUpdate>0) {
				ResultSet rs = statement.getGeneratedKeys();
				if(rs.next()) {
					int id = rs.getInt(1);
					 
					this.admin.setAdminId(id);
				}	
				return true;
			}
			return false;
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public boolean  Logins() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			String generatedColumns[] = {"AdminID"};
			// create the statement
			String query = "SELECT Username, Password FROM admin WHERE Username=? And Passoword=?)";
			PreparedStatement statement = this.connection.prepareStatement(query,generatedColumns);
			statement.setString(1, this.admin.getUsername());
			statement.setString(2, this.admin.getPassword());
			// execute the query
			 
				ResultSet rs = statement.getGeneratedKeys();
				while (rs.next()) {
					 	return true;
				}	
			return false;
			
			
		}catch(Exception ex) {
			throw ex;
		}
	}
	public Admin update() throws Exception {
		try {
			// create the statement
			String query = "UPDATE admin  SET name=? , address=? WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.admin.getName());
			statement.setString(2, this.admin.getAddress());
			statement.setInt(3, admin.getAdminId());
			// execute the query
			statement.executeUpdate();
			return this.admin;
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public void delete() throws Exception {
		try {
			// create the statement
			String query = "DELETE FROM admin WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setInt(1, admin.getAdminId());
			// execute the query
			statement.executeUpdate();
		}catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Admin> getAllAdmin() throws Exception {
		try {
			ArrayList<Admin> admins = new ArrayList<Admin>();
			String query = "SELECT * FROM admin ORDER BY name";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Admin u = new Admin();
				u.setAdminId(rs.getInt("id"));
				u.setName(rs.getString("name"));
				u.setAddress(rs.getString("address"));
				admins.add(u);
			}
			return admins;
		}
		catch(Exception ex) {
			throw ex;
		}
	}
	
	public ArrayList<Admin> searchAdmin(String[] keys, String[] values) throws Exception{
		// SELECT * FROM Admin WHERE name LIKE '%Hari%' AND address LIKE '%PCPS%' ;
		ArrayList<Admin> admins = new ArrayList<Admin>();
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
			String query = "SELECT * FROM admin"+where+" ORDER BY name";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				Admin u = new Admin();
				u.setAdminId(rs.getInt("id"));
				u.setName(rs.getString("name"));
				u.setAddress(rs.getString("address"));
				admins.add(u);
			}
		} catch (SQLException e) {
			throw new Exception(e.getMessage());
		}
		return admins;		
	}
}
