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
    public AccountService(AccountDAO acctDAO)
    {
        this.acctDAO = acctDAO;
    }

    /*
     * 
     */
    public Account registerUser(Account acct)//fix return/parameters
    {

        return acct;
    }
}
