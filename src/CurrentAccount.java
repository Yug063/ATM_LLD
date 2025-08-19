public class CurrentAccount extends Account{
    CurrentAccount(AccountType accountType, int accountNo, int balance){
        super(accountType,accountNo,balance);
    }
    @Override
    public void getAccountType(AccountType accountType){
        System.out.println("your current account is opened");
    }
}
