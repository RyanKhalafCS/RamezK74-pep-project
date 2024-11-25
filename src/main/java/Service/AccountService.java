package Service;

import Model.Account;
import DAO.AccountDAO;

public class AccountService {
    private AccountDAO acctDAO;

    /*
     * 
     */
    public AccountService()
    {
        acctDAO = new AccountDAO();
    }

    /*
     * 
     */
    public Account register(Account acct)
    {
        System.out.println("ACCUNT SERVICE REGISTER CALL...");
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
