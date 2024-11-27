package DAO.MessageDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Model.Message;
import Util.ConnectionUtil;
//FIX RETURNS. FIX COMMENTS
public class MessageDAO implements MessageDAOInterface
{
    /*
     * Inserts the given message into the "message" table.
     * If successful, returns the new message. If unsuccessful, returns null.
     * @param msg A Message object to be inserted into the "message" table.
     */
    @Override
    public Message createMessage(Message msg){
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "INSERT INTO message (posted_by, message_text, time_posted_epoch) VALUES (?, ?, ?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setInt(1, msg.getPosted_by());
            preparedStatement.setString(2, msg.getMessage_text());
            preparedStatement.setLong(3, msg.getTime_posted_epoch());

            int checkInsert = preparedStatement.executeUpdate();
            if(checkInsert == 0)
                throw new SQLException();

            ResultSet pkeyResultSet = preparedStatement.getGeneratedKeys();
            if(pkeyResultSet.next()){
                int generatedMsgID = (int) pkeyResultSet.getInt(1);
                return new Message(generatedMsgID, msg.getPosted_by(), msg.getMessage_text(), msg.getTime_posted_epoch());
            }
            throw new SQLException();//FIX
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     * Retrieves all entries from the "message" table.
     * If successful, returns the new messages. If unsuccessful, returns null.
     */
    @Override
    public List<Message> getAllMessages()
    {
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "SELECT * FROM message";
            PreparedStatement prepStatement = connection.prepareStatement(sql);
            ResultSet results = prepStatement.executeQuery();
            List<Message> messages = new ArrayList<>();
            while(results.next())
            {
                Message msg = new Message(
                    results.getInt("message_id"),
                    results.getInt("posted_by"),
                    results.getString("message_text"),
                    results.getLong("time_posted_epoch"));
                messages.add(msg);
            }
            return messages;
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     * Retrieves the messages of the user indicated by the acct_id. The messages are stored in a List.
     * If successful, returns the new messages. If unsuccessful, returns null.
     * @param acctID An int indicating which user's messages to retrieve.
     */
    @Override
    public List<Message> getMessagesByUser(int acctID)
    {
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "SELECT * FROM message WHERE posted_by = ?";
            PreparedStatement prepStatement = connection.prepareStatement(sql);
            prepStatement.setInt(1, acctID);
            ResultSet results = prepStatement.executeQuery();
            List<Message> messages = new ArrayList<>();
            while(results.next())
            {
                Message msg = new Message(
                    results.getInt("message_id"),
                    results.getInt("posted_by"),
                    results.getString("message_text"),
                    results.getLong("time_posted_epoch"));
                messages.add(msg);
            }
            return messages;
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     * Retrieves the message indicated by the msgID from the "message" table.
     * If successful, returns the message. If unsuccessful, returns null.
     * @param msgID An int indicating which message to retrieve.
     */
    @Override
    public Message getMessageByID(int msgID)
    {
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "SELECT * FROM message WHERE message_id = ?";
            PreparedStatement prepStatement = connection.prepareStatement(sql);
            prepStatement.setInt(1, msgID);
            ResultSet results = prepStatement.executeQuery();
            Message msg = null;
            if(results.next())
            {
                msg = new Message(
                    results.getInt("message_id"),
                    results.getInt("posted_by"),
                    results.getString("message_text"),
                    results.getLong("time_posted_epoch"));
            }
            return msg;//replace with null and move this return to the if block? Check other implementations.
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     * Deletes the message indicated by the msgID from the "message" table. If successful, returns the deleted 
     * message. If unsuccessful, returns null.
     * @param msgID An int indicating which message to delete.
     */
    @Override
    public Message deleteMessage(int msgID){
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "DELETE FROM message WHERE message_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, msgID);
//FIX BELOW
            Message deletedMsg = getMessageByID(msgID);
            int checkDelete = preparedStatement.executeUpdate();
            if(checkDelete == 0)
                throw new SQLException();

            return deletedMsg;
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    /*
     * Updates the message indicated by the msgID with the given text value, replacing the old message_text value.
     * If successful, returns the new message. If unsuccessful, returns null.
     * @param msgID An int indicating which message to update.
     * @param text  A String containing the new text to replace the message_text value of the given message.
     */
    @Override
    public Message updateMessage(int msgID, String text){
        try
        {
            Connection connection = ConnectionUtil.getConnection();
            String sql = "UPDATE message SET message_text = ? WHERE message_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, text);
            preparedStatement.setInt(2, msgID);
            int checkInsert = preparedStatement.executeUpdate();

            //FIX BELOW
            if(checkInsert == 0)
                throw new SQLException();//resource persistence error?

            return getMessageByID(msgID);//better way?
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
