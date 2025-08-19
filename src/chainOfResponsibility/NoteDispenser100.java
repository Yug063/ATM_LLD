package chainOfResponsibility;

public class NoteDispenser100 extends NoteDispenser {

    NoteDispenser100(DispenseChain dispenseChain, int noteValue, NoteController noteController){
        super(dispenseChain, Note.HUNDRED.getCash(), noteController);
    }
}
