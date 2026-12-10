package genericUtitlites;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {

    Connection con = null;
    Statement st = null;

    public void createToDatabase(String url, String userName, String password) throws Throwable {

        Driver driver = new Driver();
        DriverManager.registerDriver(driver);
        con = DriverManager.getConnection(url, userName, password);
    }

    public ResultSet getDataFromDataBase(String query) throws Throwable {

        st = con.createStatement();
        ResultSet result = st.executeQuery(query);
        return result;
    }

    public int updateDataQueryFromDataBase(String query) throws Throwable {

        st = con.createStatement();
        int result = st.executeUpdate(query);
        return result;
    }

    public void closeConnection() throws Throwable {

        con.close();
    }
}