package DatabaseLayer;
import Model.User;
import Helper.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DLUser {
	private User user;
	private DatabaseConnector db;
	private Connection connection;

	public DLUser() throws Exception{
		this.user = new User();
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
		 
	}
	
	public DLUser (User user) throws Exception{
		this.user = user;
		try {
			this.db = DatabaseConnector.getInstance();
			this.connection = this.db.getConnection();
		} catch (Exception ex) {
			throw ex;
		}
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	public User save() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			String generatedColumns[] = {"CustomerID"};
			//create the statement
			String query ="INSERT INTO customer(Name, Address,Email,Password,Username,Mobile,CreditCardNo,CustomerType )VALUES(?,?,?,?,?,?,?,?)";
			PreparedStatement statement = this.connection.prepareStatement(query, generatedColumns);
			statement.setString(1, this.user.getName());
			statement.setString(2, this.user.getAddress());
			statement.setString(3, this.user.getEmail());
			statement.setString(4, this.user.getPassword());
			statement.setString(5, this.user.getUsername());
			statement.setString(6, this.user.getMobile());
			statement.setString(7, this.user.getCreditcard());
			statement.setString(8, this.user.getCustomerType());
			 
			 
			// execute the query
			int noOfUpdate = statement.executeUpdate();
			if(noOfUpdate>0) {
				ResultSet rs = statement.getGeneratedKeys();
				if (rs.next()) {
					int id = rs.getInt(1);
					this.user.setUserId(id);
					
				}
			}
			return this.user;
		}catch (Exception ex) {
			throw ex;
		}
}
	public User update() throws Exception {
		try {
			
			//create the statement
			String query ="UPDATE user name=?, address=? WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.user.getName());
			statement.setString(2, this.user.getAddress());
			statement.setInt((3), this.user.getUserId());
			// execute the query
			 statement.executeUpdate();
			return this.user;
		}catch (Exception ex) {
			throw ex;
		}
	}
	public User delete() throws Exception {
		try {
			
			//create the statement
			String query ="DELETE FROM user WHERE id=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.user.getName());
			 
			// execute the query
			 statement.executeUpdate();
			return this.user;
		}catch (Exception ex) {
			throw ex;
		}
	}
	public boolean Login() throws Exception {
		try {
			// prepare for the data to be returned in case of insert
			//String generatedColumns[] = {"CustomerID"};
			//create the statement
			String query ="SELECT  Password, Username FROM customer WHERE  Password=?AND Username=?";
			PreparedStatement statement = this.connection.prepareStatement(query);
			statement.setString(1, this.user.getPassword());
			statement.setString(2, this.user.getUsername());
			// execute the query
			 ResultSet rs = statement.executeQuery();
	    	    while (rs.next()){
	    	    	

	    			return true;
	    		}
	    	    return false;
	    	    
		}catch (Exception ex) {
			throw ex;
		}
}
	
	public ArrayList <User> getAllUser() throws Exception{
		try {
			ArrayList<User> users = new ArrayList<User>();
			String query = "SELECT * FROM user ORDER BY name";
			Statement statement = this.connection.createStatement();
			ResultSet rs = statement.executeQuery(query);
			while (rs.next()) {
				User U = new User ();
				U.setUserId(rs.getInt ("Id"));
				U.setName(rs.getString ("name"));
				U.setAddress(rs.getString ("address"));
				users.add(U);
			}
			return users;
		}
		catch(Exception ex) {
			throw ex;
		}
	}
	

	 
	
	public ArrayList<User> searchUser(String[] keys, String[] values) throws Exception{
		// SELECT  * FROM user WHERE name LIKE "%Hari%" And Address Like '%PCPS'
			
				ArrayList<User> users = new ArrayList<User>();
				try {
					int keyLength = keys.length;
				    String where = "";
				    for (int i=0; i<keyLength; ++i){
				    	if(i==0) {
				    		where = where+ "WHERE "+ keys[i]+" LIKE '%"+values[i]+"%' ";
				    	}else {
				    		where = where+" AND "+keys[i]+" LIKE '%"+values[i]+"%' ";
				    	
				    	}
				    }
				    
				    String query = "SELECT *FROM user"+where+" ORDER BY name";
				    Statement statement =this.connection.createStatement();
				    ResultSet rs = statement.executeQuery(query);
				    while (rs.next()) {
						User U = new User ();
						U.setUserId(rs.getInt ("Id"));
						U.setName(rs.getString ("name"));
						U.setAddress(rs.getString ("address"));
						users.add(U);
					}
				}catch (SQLException e) {
					throw new Exception(e.getMessage());
					
				}
				return users;
	}

	
	
}
