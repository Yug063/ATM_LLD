public class SavingAccount extends Account {

    SavingAccount(AccountType accountType, int accountNo, int balance){
        super(accountType,accountNo,balance);
    }
    @Override
    public void getAccountType(AccountType accountType){
        System.out.println("your saving account is opened");
    }
}
