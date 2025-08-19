package chainOfResponsibility;

public interface DispenseChain {
    void setNextChain(DispenseChain dispenseChain);
    boolean canDispense(int amount);
    void dispense(int amount);
}
