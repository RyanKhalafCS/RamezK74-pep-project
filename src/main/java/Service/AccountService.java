package Service;

import DAO.AccountDao.*;
import Model.Account;

public class AccountService {
    private AccountDAOInterface acctDAO;

    /*
     * Instantiate the acctDAO object.
     */
    public AccountService()
    {
        if(acctDAO == null)
            acctDAO = new AccountDAO();
    }

    /*
     * Validate input, then call and return the acctDAO.register() method.
     * @param acct The acct data to be registered in the "account" table.
     * @return The account info for the entry that was created in the "account" table.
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
     * Call and return the acctDAO.login() method.
     * @param acct The acct data to be compared to entries in the "account" table.
     * @return The account info for the entry that matched the given data in the "account" table.
     */
    public Account login(Account acct)
    {
        return acctDAO.login(acct.getUsername(), acct.getPassword());
    }
}
