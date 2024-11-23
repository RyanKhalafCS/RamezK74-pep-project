package Service;

import DAO.MessageDAO;
import Model.Message;
import java.util.List;
public class MessageService {
    
    private MessageDAO msgDAO;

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
        if(msgTxt.length() > 255 || msgTxt.length() < 1 || msgDAO.getMessageByID(msgID) == null)
            return null;
        return msgDAO.updateMessage(msgID, msgTxt);
    }
}
