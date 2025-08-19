import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

public class AccountManager {
    private Map<User, Account> userAccountMap;
    private List<Account> accounts;

    AccountManager(){
        userAccountMap = new HashMap<>();
        accounts = new ArrayList<>();
    }

    public Account getUserAccount(User user) {
        return userAccountMap.get(user);
    }

    public void openAccount(AccountType accountType, User user, int accountNo, int balance) {
        Account account = AccountFactory.createAccount(accountType, accountNo, balance);
        userAccountMap.put(user, account);
        accounts.add(account);
        account.getAccountType(accountType);
    }

    public void closeAccount(User user) {
        Account account = userAccountMap.remove(user);
        if (account != null) {
            accounts.remove(account);
            System.out.println("Account closed for user: " + user);
        }
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }
}
