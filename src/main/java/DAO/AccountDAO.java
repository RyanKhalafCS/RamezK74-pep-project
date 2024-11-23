package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Util.ConnectionUtil;

public class AccountDAO {


    /*
     * does server do this after we send info to endpoint?
     */
    public boolean register(String user, String password)
    {
        Connection connection = ConnectionUtil.getConnection();
        try {
            String sql = "INSERT INTO message (posted_by, message_text, time_posted_epoch) VALUES (?, ?, ?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, user);
            preparedStatement.setString(2, password);

            int checkInsert = preparedStatement.executeUpdate();
            if(checkInsert == 0)
                throw new SQLException();

            return true;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }

    /*
     * does server do this after we send info to endpoint?
     */
    public boolean login(String username, String password)
    {
        Connection connection = ConnectionUtil.getConnection();
        try {
            String sql = "SELECT username, password FROM account WHERE username = ? AND password = ?;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet rs = preparedStatement.executeQuery();

            if(!rs.next())
                return false;
                //throw new InvalidUserInputException("Entered information is incorrect for login, please try again");

            return true;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }


}
