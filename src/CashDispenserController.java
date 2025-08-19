import chainOfResponsibility.DispenseChain;

public class CashDispenserController {
    DispenseChain chain;

    CashDispenserController(DispenseChain chain){
        this.chain=chain;
    }

    public synchronized void dispenseCash(int amount) {
        chain.dispense(amount);
    }

    public synchronized boolean canDispenseCash(int amount) {
        if (amount % 10 != 0) {
            return false;
        }
        return chain.canDispense(amount);
    }


}