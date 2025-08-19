public abstract class Account {
    private AccountType accountType;
    private int accountNo;
    private int balance;

    Account(AccountType accountType, int accountNo, int balance){
        this.accountType=accountType;
        this.accountNo=accountNo;
        this.balance=balance;
    }
    // getAccountNo
    public int getAccountNo(){
        return accountNo;
    }
    // setAccountno
    public void setAccountNo(int accountNo){
        this.accountNo=accountNo;
    }
    // get balance
    public int getBalance(){
        return balance;
    }
    // setBalance
    public void setBalance(int balance){
        this.balance= balance;
    }
    public abstract void getAccountType(AccountType accountType);
}
