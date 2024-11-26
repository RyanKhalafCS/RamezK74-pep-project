package Service;

import Model.Message;
import java.util.List;
import DAO.MessageDAO.*;

public class MessageService {
    
    private MessageDAOInterface msgDAO;

    /*
     * 
     */
    public MessageService()
    {
        msgDAO = new MessageDAO();
    }

    /*
     * 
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
