package DAO.AccountDao;
import Model.Account;

public interface AccountDAOInterface {
    Account register(String username, String password);
    Account login(String username, String password);
}