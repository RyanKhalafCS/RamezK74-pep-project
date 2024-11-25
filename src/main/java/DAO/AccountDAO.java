package DAO;

import Model.Account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Util.ConnectionUtil;

public class AccountDAO {


    /*
     *
     */
    public Account register(String username, String password)
    {
        try
        {
            System.out.println("REGISTERING USER...");
            Connection connection = ConnectionUtil.getConnection();
            String sql = "INSERT INTO message (posted_by, message_text, time_posted_epoch) VALUES (?, ?, ?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            int checkInsert = preparedStatement.executeUpdate();
            if(checkInsert == 0)
                throw new SQLException();

            ResultSet pkeyResultSet = preparedStatement.getGeneratedKeys();
            if(pkeyResultSet.next()){
                int generatedAcctID = (int) pkeyResultSet.getInt(1);
                return new Account(generatedAcctID, username, password);
            }

            //return login(username, password);//INSTEAD OF LOGIN, USE RESULTSET GET GENERATED KEY.
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     *
     */
    public Account login(String username, String password)
    {
        try {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "SELECT account_id FROM account WHERE username = ? AND password = ?;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet rs = preparedStatement.executeQuery();

            if(!rs.next())
                throw new SQLException();//throw new InvalidUserInputException("Entered information is incorrect for login, please try again");

            return new Account(rs.getInt("account_id"), username, password);
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }


}
