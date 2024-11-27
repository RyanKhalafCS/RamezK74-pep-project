package Service;

import DAO.AccountDao.*;
import Model.Account;

public class AccountService {
    private AccountDAOInterface acctDAO;

    /*
     * 
     */
    public AccountService()
    {
        if(acctDAO == null)
            acctDAO = new AccountDAO();
    }

    /*
     * 
     */
    public Account register(Account acct)
    {
        boolean acctExists = (acctDAO.login(acct.getUsername(), acct.getPassword()) != null)? true : false;
        if(acctExists)
            return null;
        if(acct.getUsername().length() == 0 || acct.getPassword().length() < 4)
            return null;
        return acctDAO.register(acct.getUsername(), acct.getPassword());
    }

    /*
     * 
     */
    public Account login(Account acct)
    {
        return acctDAO.login(acct.getUsername(), acct.getPassword());
    }
}
