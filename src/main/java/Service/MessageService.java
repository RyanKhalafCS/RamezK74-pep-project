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
     * Inserts the given message into the "message" table.
     * If successful, returns the new message. If unsuccessful, returns null.
     * @param msg A Message object to be inserted into the "message" table.
     */
    public Message createMessage(Message msg)
    {
        if(msg.getMessage_text().length() == 0 || msg.getMessage_text().length() > 255)
            return null;
        return msgDAO.createMessage(msg);
    }

    /*
     * 
     */
    public List<Message> getAllMessages()
    {
        return msgDAO.getAllMessages();
    }

    /*
     * 
     */
    public List<Message> getMessagesByUser(int acctID)
    {
        return msgDAO.getMessagesByUser(acctID);
    }

    /*
     * 
     */
    public Message getMessageByID(int msgID)
    {
        return msgDAO.getMessageByID(msgID);
    }

    /*
     * 
     */
    public Message deleteMessage(int msgID)
    {
        if(msgDAO.getMessageByID(msgID) == null)
            return null;
        return msgDAO.deleteMessage(msgID);
    }

    /*
     * 
     */
    public Message updateMessage(int msgID, String msgTxt)
    {
        if(msgTxt.length() == 0 || msgTxt.length() > 255 || msgDAO.getMessageByID(msgID) == null)
            return null;
        return msgDAO.updateMessage(msgID, msgTxt);
    }
}
