package Service;

import java.util.List;
import DAO.MessageDAO.*;
import Model.Message;

public class MessageService {
    private MessageDAOInterface msgDAO;

    /*
     * Instantiates the msgDao object.
     */
    public MessageService()
    {
        if(msgDAO == null)
            msgDAO = new MessageDAO();
    }

    /*
     * Validate input, then call and return the msgDAO.createMessage() method.
     * @param msg A Message object to be inserted into the "message" table.
     * @return A Message object containing the newly created message.
     */
    public Message createMessage(Message msg)
    {
        if(msg.getMessage_text().length() == 0 || msg.getMessage_text().length() > 255)
            return null;
        return msgDAO.createMessage(msg);
    }

    /*
     * Call and return the msgDAO.getAllMessages() method.
     * @return A List of all Message objects in the "message" table.
     */
    public List<Message> getAllMessages()
    {
        return msgDAO.getAllMessages();
    }

    /*
     * Call and return the msgDAO.getMessageByUser method.
     * @param acctID An integer referencing an account_id in the "account" table.
     * @return A List of all entries in the "message" table created by the given user.
     */
    public List<Message> getMessagesByUser(int acctID)
    {
        return msgDAO.getMessagesByUser(acctID);
    }

    /*
     * Call and return the msgDAO.getMessageByID() method.
     * @param msgID The message_id of an entry in the "message" table.
     * @return A Message object containing the data corresponds to the given message_id 
     *         in the "message" table.
     */
    public Message getMessageByID(int msgID)
    {
        return msgDAO.getMessageByID(msgID);
    }

    /*
     * Validate input, then call and return the msgDAO.deleteMessage() method.
     * @param msgID The message_id of an entry to be deleted from the "message" table.
     * @return A Message object containing the deleted message.
     */
    public Message deleteMessage(int msgID)
    {
        if(msgDAO.getMessageByID(msgID) == null)
            return null;
        return msgDAO.deleteMessage(msgID);
    }

    /*
     * Validate input, then call and return the msgDAO.updateMessage() method.
     * @param msgID The message_id of an entry to be updated in the "message" table.
     * @param msgTxt The message_text data to replace the old message_text data of a given 
     *               entry in the "message" table.
     * @return A Message object containing the updated message.
     */
    public Message updateMessage(int msgID, String msgTxt)
    {
        if(msgTxt.length() == 0 || msgTxt.length() > 255 || msgDAO.getMessageByID(msgID) == null)
            return null;
        return msgDAO.updateMessage(msgID, msgTxt);
    }
}
