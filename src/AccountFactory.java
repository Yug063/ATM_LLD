public class AccountFactory {
    public static Account createAccount(AccountType type, int accountNo, int balance) {
        switch (type) {
            case CURRENT_ACCOUNT:
                return new CurrentAccount(type, accountNo, balance);
            case SAVING_ACCOUNT:
                return new SavingAccount(type, accountNo, balance);
            default:
                throw new IllegalArgumentException("This type of account is not available in our Banking System");
        }
    }
}
