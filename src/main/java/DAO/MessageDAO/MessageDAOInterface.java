package DAO.MessageDAO;
import java.util.List;

import Model.Message;

public interface MessageDAOInterface {
    Message createMessage(Message msg);
    List<Message> getAllMessages();
    List<Message> getMessagesByUser(int acctId);
    Message getMessageByID(int Msgid);
    Message deleteMessage(int Msgid);
    Message updateMessage(int Msgid, String text);
}
