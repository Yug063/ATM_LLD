package chainOfResponsibility;

public class NoteDispenser implements DispenseChain {
    DispenseChain dispenseChain;
    int noteValue;
    NoteController noteController;

    NoteDispenser(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        this.dispenseChain=dispenseChain;
        this.noteValue=noteValue;
        this.noteController=noteController;
    }

    @Override
    public void setNextChain(DispenseChain dispenseChain){
        this.dispenseChain = dispenseChain;
    }

    @Override
    public synchronized boolean canDispense(int amount){
        if (amount < 0) return false;
        if (amount == 0) return true;

        int numToUse = Math.min(amount / noteValue, noteController.getNoteCount(noteValue));
        int remainingAmount = amount - (numToUse * noteValue);

        if (remainingAmount == 0) return true;
        if (this.dispenseChain != null) {
            return this.dispenseChain.canDispense(remainingAmount);
        }
        return false;
    }

    @Override
    public synchronized void dispense(int amount) {
        if (amount >= noteValue) {
            int numToDispense = Math.min(amount / noteValue, this.noteController.getNoteCount(noteValue));
            int remainingAmount = amount - (numToDispense * noteValue);

            if (numToDispense > 0) {
                System.out.println("Dispensing " + numToDispense + " x $" + noteValue + " note(s)");
                int count = noteController.getNoteCount(noteValue);
                this.noteController.setOrAddNoteCount(noteValue,count - numToDispense);
            }

            if (remainingAmount > 0 && this.dispenseChain != null) {
                this.dispenseChain.dispense(remainingAmount);
            }
        } else if (this.dispenseChain != null) {
            this.dispenseChain.dispense(amount);
        }
    }
}
