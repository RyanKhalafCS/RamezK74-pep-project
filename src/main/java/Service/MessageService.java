package Service;

import DAO.MessageDAO;

public class MessageService {
    
    private MessageDAO msgDAO;

    public MessageService()
    {
        msgDAO = new MessageDAO();
    }
}
